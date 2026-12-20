package com.currencyforward.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/dollar")
public class DollarServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

   
    public DollarServlet() {
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		PrintWriter pw = response.getWriter();
		
		int amount = Integer.parseInt(request.getParameter("txtAmount"));
		
		int ans =amount / 94;
		
		pw.println("<h1>"+amount+"rupees in Dollars is :"+ans+"</h1>");
	}

}
