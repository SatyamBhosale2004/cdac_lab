package com.cdac.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfiguration {
	/*
	 * configure spring bean to customize spring sec filter chain
	 */
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) {
		/*
		 * hhtpsecurity builder of sec filter chain after all customization -> build the
		 * chain 1. disable csrf protection
		 */
		http.csrf(csrf -> csrf.disable());
		// 2. disbale creation of httpsession
		http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		// 3 retain basic auth scheme for supp rest clients not form cuz its not mvc
		http.httpBasic(Customizer.withDefaults());// username pwd filter for form based here it keeps basic auth filter
		// 4 add url based authorization rules first is public endpoint
		http.authorizeHttpRequests(request -> request.requestMatchers("/v3/api-docs/**", "/swagger-ui/**").permitAll()//anyone can directly access swagger endpoints
				//anyone can directly access all companies access
				.requestMatchers(HttpMethod.GET,"/comapnies").permitAll()
				//only admin can add new company details 
				.requestMatchers(HttpMethod.POST, "/companies").hasRole("ADMIN")
				//only loggedin candidate can apply for jobs
				.requestMatchers(HttpMethod.POST, "/job-applications").hasRole("CANDIDATE")
				//only company user can update the comapny details
				.requestMatchers(HttpMethod.PUT, "/companies").hasRole("COMPANY")
				//any remaining req needs only authentication 
				.anyRequest().authenticated());
		return http.build();
	}
}
