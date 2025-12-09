package com.practise;

class Node{
	int data; //instance
	Node next;
	
	public Node(int data) {
		this.data=data; //local
		this.next=null;
	}
	
	Node(){
		System.out.println("Node contructor is called");//default constructor
	}
}
public class LinkedlistDemo {
	public static void main(String [] args) {
		Node head =new Node(100);
		head.next=new Node(200);
		head.next.next=new Node(300);
		while(head!=null) {
			System.out.println(head.data);
			head=head.next;
		}
		
		
	}

}
