package com.cdac.web;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.annotation.WebFilter;
import java.io.IOException;

@WebFilter("/*")

public class RequestTimingFilter implements Filter{
	@Override public void doFilter(ServletRequest request,ServletResponse response, FilterChain chain) throws IOException, ServletException {
		HttpServletRequest req = (HttpServletRequest) request;
		long start = System.currentTimeMillis();
		req.setCharacterEncoding("UTF-8");
		chain.doFilter(request, response);
		long elapsed = System.currentTimeMillis();
		System.out.println("Filter " + req.getMethod() + " " +req.getRequestURI() + " -> " + elapsed + " ms");
	}
}
