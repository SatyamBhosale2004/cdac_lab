package com.cdac.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // to declare spring config class
@EnableWebSecurity // to enable spring security
@EnableMethodSecurity // to enable method level access control rules
public class SecurityConfiguration {
	/*
	 * Configure spring bean 
	 * - to customize Spring security filter chain
	 */
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) {
		//HttpSecurity - builder of securityFilterChain
		//after all customizations -> build the chain
		//1. Disable CSRF protection
		http.csrf(csrf -> csrf.disable());
		//2. Disable creation of HttpSession
		http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		//3. Retain only Basic Auth scheme for supporting REST Clients
		http.httpBasic(Customizer.withDefaults());//keeps BasicAuthFilter
		//4. Add URL based authorization rules
		//4.1 
		http.authorizeHttpRequests(request -> 
		//anyone can directly access swagger endpoints
		request.requestMatchers("/v3/api-docs/**","/swagger-ui/**").permitAll()
		//anyone can directly access details of all companies
		.requestMatchers(HttpMethod.GET,"/companies").permitAll()
		//only admin can add new company details
		.requestMatchers(HttpMethod.POST,"/companies").hasRole("ADMIN")
		//only candidate can apply for job
		.requestMatchers(HttpMethod.POST,"/job-applications").hasRole("CANDIDATE")
		//only company user can update the company details
		.requestMatchers(HttpMethod.PUT,"/companies").hasRole("COMPANY")
		//any remaining request needs only authentication
		.anyRequest().authenticated()
		);
		return http.build();
	}
	//configure password encoder bean
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

}
