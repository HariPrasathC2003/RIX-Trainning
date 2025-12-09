package com.searchdemo;

class Node{
	int data;
	Node next;
	
	Node(int data){
		this.data=data;
		this.next=null;
	}
}
class Single{
	Node head =null;
	Node tail =null;
	public void insert(int data) {
		Node newnode=new Node(data);
		if(head == null) {
			head =newnode;
			tail =head;
		}
		else {
			tail.next=newnode;
			tail=newnode;
		}
		
	}
	
	public void insertAtfront(int data) {
		Node newnode =new Node(data);
		if(head ==null) {
			head=newnode;
		}
		else {
			newnode.next=head;
			head =newnode;
		}
		
	}
	
	public void insertAtend(int data) {
		Node newnode =new Node(data);
		if(head ==null) {
			System.out.println("no element");
		}
		else {
			tail.next=newnode;
			tail=newnode;
		}
	}
	
	public void insertAfterElement(int ele ,int data) {
		Node newnode =new Node(data);
		if(head ==null) {
			System.out.println("No element present");
			return;
		}
		Node temp =head;
		while (temp!=null && temp.data!=ele) {
			temp=temp.next;
		}
		if(temp==null) {
			System.out.println("Element not found");
			return;
		}
		newnode.next=temp.next;
		temp.next=newnode;
		
	}
	
	
	public void deletehead () {
		if(head ==null) {
			System.out.println("Linkedlist is empty");
			return;
		}
		head=head.next;
		
	}
	
	
	public void deletetail () {
		Node temp =head;
		while(temp.next.next!=null) {
			temp=temp.next;
		}
		temp.next=null;
		tail=temp;
	}
	
	
	
	public void deleteElement (int elem) {
		
		if(head ==null ) {
			System.out.println("Linkedlist is empty");
		}
		if(head.data ==elem) {
			head=head.next;
			return;
		}
		Node prev =null;
		Node temp =head;
		while(temp!=null && temp.data!=elem) {
			prev =temp;
			temp=temp.next;
		}
		if(prev.next==null) {
			tail =prev;
			return;
		}
		prev.next=temp.next;
	}
	
	
	public int length() {
		int count=0;
		Node temp =head;
		while(temp!=null) {
			count++;
			temp=temp.next;
		}
		return count;
	}
	
	
	public void deleteByposition(int position) {
		if(position<1 ||position>length()) {
			System.out.println("Invalid position");
			return;
		}
		if(position ==1) {
			head =head.next;
			return;
		}
		Node temp =head;
		for(int i=1;i<position-1;i++) {
			temp=temp.next;
		}
		temp.next=temp.next.next;
	}
	
	
	public void display() {
		Node temp =head;
		while(temp!=null) {
			System.out.print(temp.data+"-->");
			temp=temp.next;
			
		}
	}
}





public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Single LL =new Single();
		LL.insert(1);
		LL.insert(2);

		LL.insertAtfront(0);
		LL.insertAtend(3);
		LL.insertAfterElement(2, 4);
		LL.display();
		
		System.out.println("");
		System.out.println(LL.length());
		LL.deleteByposition(4);
		LL.display();
		
	
		

	}

}
