package com.cdac.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lombok.RequiredArgsConstructor;

@Configuration // to declare spring config class
@EnableWebSecurity // to enable spring security
@EnableMethodSecurity // to enable method level access control rules
@RequiredArgsConstructor
public class SecurityConfiguration {
	//dependecny
	private final CustomJwtVerificationFilter jwtFilter;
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
		//4. Add URL based authorization rules
		//4.1 
		http.authorizeHttpRequests(request -> 
		//anyone can directly access swagger endpoints
		request.requestMatchers("/v3/api-docs/**","/swagger-ui/**").permitAll()
		//anyone can directly access user sign in
		.requestMatchers(HttpMethod.POST,"/users/signin").permitAll()
		//anyone can directly access details of all companies
				.requestMatchers(HttpMethod.GET,"/companies").permitAll()
		//ONLY FOR TEMPORARY ENCODING
		.requestMatchers(HttpMethod.PATCH,"/admin/password-encode").permitAll()
		//only admin can add new company details
		.requestMatchers(HttpMethod.POST,"/companies").hasRole("ADMIN")
		//only candidate can apply for job
		.requestMatchers(HttpMethod.POST,"/job-applications").hasRole("CANDIDATE")
		//only company user can update the company details
		.requestMatchers(HttpMethod.PUT,"/companies").hasRole("COMPANY")
		//any remaining request needs only authentication
		.anyRequest().authenticated()
		);
		//add custom jwt filter before usernamepassword auth filter
		http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
		return http.build();
	}
	//configure PasswordEncoder as spring bean
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	/*configure AuthenticationManager as spring bean , so that it can be injected in other spring bean (UserAuthService)
	 * Add method argument as - AuthConfiguration(supplier of auth mgr)
	 */
	
	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration config) 	{
		return config.getAuthenticationManager();
	}

}
