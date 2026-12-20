package com.currencyforward.servlet;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import jakarta.servlet.RequestDispatcher;

@WebServlet("/getdata")
public class InputServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InputServlet() {
	}

	@Override protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
		String choice = req.getParameter("radCurrency");
		String pageUrl = switch (choice) {
		case "d" -> "dollar";
		case "p" -> "pound";
		default -> "index.html";
		};
		RequestDispatcher ds = req.getRequestDispatcher(pageUrl);
		ds.include(req, res);
	}

}
