package com.errorhandling.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import jakarta.servlet.annotation.WebServlet;
public class ErrorServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, 
HttpServletResponse response) throws ServletException, IOException 
	{
		response.setContentType("text/html; charset=UTF-8");
		PrintWriter pw = response.getWriter();
		
		pw.println("<!DOCTYPE html>");
		pw.println("<html>");
		pw.println("<head>");
		pw.println("<title>Error Demo</title>");
		pw.println("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">");
		pw.println("<link rel=\"stylesheet\" href=\"https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/css/bootstrap.min.css\">");
		pw.println("<script src=\"https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js\"></script>");
		pw.println("<script src=\"https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/js/bootstrap.min.js\"></script>");
		pw.println("</head>");
		pw.println("<body>");
		pw.println("<div class=\"container\">");
		Integer statusCode = (Integer) request.getAttribute("jakarta.servlet.error.status_code");
		
		if(statusCode != null && statusCode == 404) {
			pw.println("<h1 style=color:red>Requested page is not available</h1>");
			pw.println("<h1 style=color:green>Requested page is :" + (String) request.getAttribute("jakarta.servlet.error.request_uri") + "</h1>");	
		}
		
		Throwable th = (Throwable) request.getAttribute("jakarta.servlet.error.exception");
		if(th != null)
			pw.println("<h1 style=color:red> exception is : "+ th + "</h1>");
	}
	
}