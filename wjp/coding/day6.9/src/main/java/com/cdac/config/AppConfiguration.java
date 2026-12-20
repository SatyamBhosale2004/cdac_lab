package com.cdac.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.cdac.dependency.CricketCoach;

@Configuration // declares java config class
@ComponentScan(basePackages= "com.cdac")//to specifiy the base package for scanning sp beans equivalent to <context: component-scan>
/*
 * Note
 * what are diff ways to declare any java class as a spring bean?
 * 1. xml approach <bean id class/>
 * 2. hybrid - stereotype component @Component @Controller and all
 * 3. 3rd party class config class 
 * in config class use @bean annotated methods
 */
public class AppConfiguration {
	//add method to return a spring bean - @Bean
	@Bean("cricket")
	CricketCoach cricketCoach() {
		System.out.println("configuring cricket coeach - @Bean");
		return new CricketCoach();
	}
}
