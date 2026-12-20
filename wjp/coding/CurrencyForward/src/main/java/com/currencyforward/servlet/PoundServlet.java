package com.currencyforward.servlet;


import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/pound")
public class PoundServlet extends HttpServlet{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public PoundServlet() {}
	
	@Override protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
		res.setContentType("text/html");
		int amount = Integer.parseInt(req.getParameter("txtAmount"));
		int ans = amount /80;
		
		PrintWriter out = res.getWriter();
		out.println("<h1>"+amount+" rupees in pound is "+ans+"</h1>");
	}		
}
