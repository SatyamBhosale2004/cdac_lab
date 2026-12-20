package com.cdac.security;

import java.util.Date;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.cdac.entities.LoginDetails;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;

/*
 * helper class
 * - JWT generation 
 * - JWT Verification
 */
@Component //to declare a spring bean - can be injected in any other spring bean
@Slf4j
public class JwtUtils {
	//for injecting the value of property (equivalent to name & value pair in xml)
	@Value("${jwt.secret}")//SpEL - spring expression language
	private String jwtSecret;
	@Value("${jwt.expiration}")
	private long jwtExpirationTime;
	private SecretKey secretKey;
	
	@PostConstruct
	public void myInit() {
		log.info("init {} {} ",jwtSecret,jwtExpirationTime);
		//creating symmetric secret key to be used for signing & verification of JWT
		secretKey=Keys.hmacShaKeyFor(jwtSecret.getBytes());
		log.info("secret key created !");
	}
	
	/*
	 * Add a method to generate JWT
	 * - will be called by UserService - upon successful authentication
	 */
	public String generateJwt(LoginDetails details)
	{
		Date now=new Date();
		log.info("in jwt generate {} "+details);
		//build the token
		return Jwts.builder() //JWT builder 
				.subject(details.getEmail())//added subject claim
				.issuedAt(now)//added issued at claim
				.expiration(new Date(now.getTime()+jwtExpirationTime)) //added expr claim
				.claims(Map.of("user_id", details.getId(), 
						"user_role", details.getRole().name()))//adding map of custom claims
				.signWith(secretKey)
				.compact();
				
	}
	/*
	 * Add a method to validate JWT
	 * - in case of success -> return the JWT payload -> Claims
	 * - called by custom JWT verification filter
	 */
	public Claims verifyJwt(String jwt) {
		return Jwts.parser() //created parser 
				.verifyWith(secretKey) //used the same secret key for verification
				.build() //built the parser
				.parseSignedClaims(jwt) //validation
				.getPayload();//extracting payload -> Claims
	}
	
	
	
	

}
