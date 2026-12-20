package com.cdac.web;

import com.cdac.dao.BookDao;
import com.cdac.model.Book;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.sql.SQLException;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = { "/books", "/library" }, loadOnStartup = 1)

public class LibraryServlet extends HttpServlet {
	private BookDao bookDao;

	@Override
	public void init() throws ServletException {
		this.bookDao = (BookDao) getServletContext().getAttribute("bookDao");
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		HttpSession session = req.getSession(true);
		Integer visits = (Integer) session.getAttribute("visits");
		visits = (visits == null) ? 1 : visits + 1;
		session.setAttribute("visits", visits);
		res.setContentType("text/html; charset=UTF-8");
		try (PrintWriter out = res.getWriter()) {
			List<Book> books = bookDao.findAll();

			out.println("<!DOCTYPE html><html><body>");
			out.println("<h2>Library Management (Your Session Visits: " + visits + ")</h2>");
			out.println("<form method='POST' action='books'>");
			out.println("Title: <input name='title' required> Author: <input name = 'author' required>");
			out.println("Price: <input name = 'price' type='number' step='0.0.1' required>");
			out.println("<button type = 'submit'>Add Book</button></form><hr>");
			out.println("<ul>");
			for (Book b : books) {
				out.println("<li>#" + b.getId() + " - " + b.getTitle() + " by " + b.getAuthor() + "(₹" + b.getPrice()
						+ ")</li>");
			}
			out.println("</ul></body></html>");
		}catch (SQLException e) {
			throw new ServletException("Database read failed", e);
		}
	}
	
	@Override protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
		String title = req.getParameter("title");
		String author = req.getParameter("author");
		double price = Double.parseDouble(req.getParameter("price"));
		try {
			bookDao.save(new Book(author.trim(), title.trim(), price));
			res.sendRedirect(req.getContextPath() + "/books");
		}catch(SQLException e) {
			throw new ServletException("Database insert failed", e);
		}
	}

}