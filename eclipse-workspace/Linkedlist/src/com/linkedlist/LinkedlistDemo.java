package com.linkedlist;


class Node{
	//Object data; //instance
	Employee data;
	Node next;
	
	//public Node(Object data) {
	 public Node (Employee data) {
		this.data=data; //local
		this.next=null;
	}
	
	Node(){
		System.out.println("Node contructor is called");//default constructor
	}
}
public class LinkedlistDemo {
	public static void main(String [] args) {
		Employee e1=new Employee(101," Hari",20);
		Employee e2=new Employee(102," Zap",20);
		Employee e3=new Employee(103," Mak",20);
//		Node head =new Node(new  Employee(1,"hari",20));
//		head.next=new Node(new Employee(2,"Kamalesh",21));
//		head.next.next=new Node(new Employee(3,"mathava",22));
		Node head =new Node(e1);
		head.next=new Node(e2);
		head.next.next=new Node(e3);
		while(head!=null) {
			System.out.println(head.data);
			head=head.next;
		}
		
		
	}

}
