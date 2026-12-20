package com.errorhandling.servlet;


import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.annotation.WebServlet;


@WebServlet("/accept")
public class DivisionServlet extends HttpServlet{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	public DivisionServlet(){}
	
	@Override protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException,IOException{
		res.setContentType("text/html; charset=UTF-8");
		PrintWriter out = res.getWriter();
		int fnum= Integer.parseInt(req.getParameter("fnum"));
		int snum= Integer.parseInt(req.getParameter("snum"));
		int ans = fnum/snum;
		
		out.println("<!DOCTYPE html>");
		out.println("<html");
		out.println("<head>");
		out.println("<title> Div </title>");
		out.println("<body>");
		out.println("<h1>Division of "+fnum+" and " +snum+ " is "+ans+ "</h1>");
		out.println("</body>");
		out.println("</html");
		
		
	}
}
