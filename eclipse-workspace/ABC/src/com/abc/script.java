package com.abc;
import java.util.*;

abstract class script {
	private int id;
	@Override
	public String toString() {
		return "script [id=" + id + ", name=" + name + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	private String name;
	abstract void dispalay();
	public script(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

}

class Child extends script{
	private int val;

	public Child(int id, String name,int v) {
		super(id, name);
		// TODO Auto-generated constructor stub
		this.val=v;
		
	}

	@Override
	void dispalay() {
		// TODO Auto-generated method stub
		System.out.println(getId());
		System.out.println(getName());
		System.out.println(val);
		
	}
	

	
}




class Imp {
	
	LinkedList<script>data=new LinkedList<>();
	
	public void add(script s) {
		data.add(s);
		System.out.println("Added successfully");
	}
	
	public void d() {
		for(script i : data) {
			System.out.println(i.toString());
		}
	}
	
}
