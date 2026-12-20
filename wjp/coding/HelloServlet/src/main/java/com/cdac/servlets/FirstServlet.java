package com.cdac.servlets;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class FirstServlet
 */
//URL Pattern or URL Mapping  /welcome
//@WebServlet({"/FirstServlet","/welcome"})
//@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public FirstServlet() {
		System.out.println("Inside constructor :" + this.getClass().getSimpleName() );
	}
	
	public void init(ServletConfig config) throws ServletException {
		System.out.println("Inside init() :" + this.getClass().getSimpleName() );
	}

	/**
	 * @see Servlet#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, 
			HttpServletResponse response) 
					throws ServletException, IOException {
			
		System.out.println("Inside service() :" + this.getClass().getSimpleName() );
		
		response.setContentType("text/html");
		try(PrintWriter out =response.getWriter()){
			out.println("<HTML>");
			out.println("<HEAD>");
			out.println("<TITLE>FirstServlet</TITLE>");
			out.println("</HEAD>");
			out.println("<BODY>");
			out.println("<H1>Hello from first servlet :"+ Thread.currentThread()+"</H1>");
			out.println("</BODY>");
			out.println("</HTML>");
		}
	}

}
