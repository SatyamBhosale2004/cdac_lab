package com.cdac.dao;

import java.util.*;
import java.sql.*;
import com.cdac.model.Book;


public class BookDao {
	private final String url;
	private final String user;
	private final String pass;
	
	public BookDao(String url,String user,String pass) {
		this.url=url;
		this.user=user;
		this.pass=pass;
		try {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	    } catch (ClassNotFoundException e) {
	        throw new RuntimeException("MySQL JDBC Driver not found in WEB-INF/lib", e);
	    }
	}
	
	//connection formation
	private Connection getConnection() throws SQLException{
		return DriverManager.getConnection(url,user,pass);
	}
	//read books
	public List<Book> findAll() throws SQLException{
		List<Book> list = new ArrayList<>();
		String sql = "select id, title, author, price from books order by id desc";
		try(Connection con = getConnection();PreparedStatement ps = con.prepareStatement(sql);ResultSet rs = ps.executeQuery()){
			while(rs.next()) {
				list.add(new Book(rs.getInt("id"),rs.getString("author"),rs.getString("title"),rs.getDouble("price")));
			}
		}
		return list;
	}
	
	//insert book details
	
	public void save(Book book) throws SQLException{
		String sql = "insert into books(author,title,price) values (?, ?, ?)";
		try(Connection con = getConnection();PreparedStatement ps = con.prepareStatement(sql);){
			ps.setString(1,book.getAuthor());
			ps.setString(2,book.getTitle());
			ps.setDouble(3,book.getPrice());
			ps.executeUpdate();
		}
	}
}
