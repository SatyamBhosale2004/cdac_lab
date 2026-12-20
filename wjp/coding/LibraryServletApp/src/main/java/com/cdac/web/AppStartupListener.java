package com.cdac.web;

import com.cdac.dao.BookDao;
import java.util.concurrent.atomic.AtomicInteger;//thread safe
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.http.HttpSessionListener;
import jakarta.servlet.annotation.WebListener;//url mapping

@WebListener //annotation

public class AppStartupListener implements ServletContextListener,HttpSessionListener{
	private final AtomicInteger activeSessions = new AtomicInteger(0);
	//dao once only for shared data once when app starts so dao not again and again generated for each session
	@Override public void contextInitialized(ServletContextEvent sce) {
		BookDao dao = new BookDao("jdbc:mysql://localhost:3306/library_db","root","Satyam2004#");
		
		//fetch servlet context
		sce.getServletContext().setAttribute("bookDao",dao);
		sce.getServletContext().setAttribute("activeSessions", activeSessions);
		System.out.println("Listener: LibraryApp initialized and bookdao is registered");
	}
	//get sessions automatically whenever app starts
	@Override public void sessionCreated(HttpSessionEvent se) {
		System.out.println("Listener active sessions: "+activeSessions.incrementAndGet());
	}
	//same for destory
	@Override public void sessionDestroyed(HttpSessionEvent se) {
		System.out.println("Listener active sessions: "+activeSessions.decrementAndGet());
	}
	//app shutdown
	@Override public void contextDestroyed(ServletContextEvent sce) {
		System.out.println("Listener: Library App shutting down cleanly");
	}
}