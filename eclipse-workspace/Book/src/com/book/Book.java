package com.book;
import java.util.*;
public class Book {
	private int id;
	private String title;
	private String author;
	private int price;
	
	List<Book>books =new LinkedList<>();
	Scanner sc =new Scanner (System.in);
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getPublisher() {
		return publisher;
	}
	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}
	public Book(int id, String title, String author, int price, String publisher) {
		super();
		this.id = id;
		this.title = title;
		this.author = author;
		this.price = price;
		this.publisher = publisher;
	}
	public Book() {
		
	}
	private String publisher;
	@Override
	public String toString() {
		return "Book [id=" + id + ", title=" + title + ", author=" + author + ", price=" + price + ", publisher="
				+ publisher + "]";
	}
	
	
	
	public String add(Book b) {
		books.add(b);
		return "Book Added Successfully!";
	}
	
	public void Display() {
		for(Book i : books) {
			System.out.println(i);
		}
	}
	
	public String searchbyid(int id) {
		for(Book i : books) {
			if(i.getId()==id) {
				System.out.println(i+"\n");
				return"Book Found..!\n";
				
			}
			
		}return null;
		
	}
	
	public String updatebyid(int id) {
		for(Book i : books) {
			if(i.getId()==id) {
				System.out.println("Enter new Title : ");
				i.setTitle(sc.next());
				System.out.println("Enter new Author : ");
				i.setAuthor(sc.next());
				System.out.println("Enter new Price : ");
				i.setPrice(sc.nextInt());
				System.out.println("Enter new Publisher : ");
				i.setPublisher(sc.next());
				return"Book Updated Successfully..!";
				
			}
		}return null;
	}
	
	
	public String deletebyid(int id) {
		for(Book i : books) {
			if(i.getId()==id) {
				books.remove(i);
				return "Book Deleted Successfully..!";
			}
		}return null;
	}
	
	
	

}
