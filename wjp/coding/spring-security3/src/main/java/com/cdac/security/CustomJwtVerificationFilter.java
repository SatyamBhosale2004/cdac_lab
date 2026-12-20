package com.cdac.security;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class CustomJwtVerificationFilter extends OncePerRequestFilter {
	// dependency
	private final JwtUtils jwtUtils;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		try {
			// 1 check if req has authoriz header
			// if yes extract valye
			String headerValue = request.getHeader("Authorization");
			/*
			 * 2check if header value starts with bearer if yes extract jwt
			 */
			if (headerValue != null && headerValue.startsWith("Bearer ")) {
				String jwt = headerValue.substring(7);
				log.info("Jwt found {} ", jwt);
				/*
				 * validate jwt now using jwtutils.java
				 */
				Claims claims = jwtUtils.verifyJwt(jwt);
				log.info("jwt verified");
				/*
				 * 4 extract custom claims from payload obj
				 */
				Long userId = claims.get("user_id", Long.class);
				String role = claims.get("user_role", String.class);

				/*
				 * 5 create authenticate object -UsernamePasswordAuthenticationToken(Object
				 * principal,Object credentials, Collection<? extends
				 * GrantedAuthority>authorities)
				 * 
				 */
				UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userId,
						null, List.of(new SimpleGrantedAuthority(role)));
				/*
				 * 6 Store this Authentication obj under SecurityContext
				 * so that other authecntiocan filters will not perform any further authneticaion
				 * authorization filter will get collection of granter auth(role relate info)
				 * 
				 */
				SecurityContextHolder.getContext().setAuthentication(authentication);
			} else {
				log.info("Jwt not found !");
			}
			/*
			 * 7 continue with the remaning filter chain
			 * 
			 */
			filterChain.doFilter(request, response);
		} catch (Exception e) {
			// jwt => invlaif ->
			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);// sc 401
			response.getWriter().print("Jwt verification failed");
			return;// sends the error resp to client
		}
	}

}
