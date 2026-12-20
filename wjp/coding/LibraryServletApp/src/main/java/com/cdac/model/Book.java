package com.cdac.model;

public class Book {
	private int id;
	private String author;
	private String title;
	private double price;
	
	public Book() {}//for hibernate or else it throws instantiation error no default const present basically used in reflection
	public Book(int id,String author,String title,double price) {
		this.id=id;
		this.author=author;
		this.title=title;
		this.price= price;
	}
	public Book(String author,String title,double price) {
		this(0,author,title,price);
	}
	
	public int getId() { return id;}
	public String getAuthor() { return author;}
	public String getTitle() { return title;}
	public double getPrice() { return price;}
	
}