package com.policy;

import java.util.*;

abstract class Customer {
	private String id;
	public Customer(String id, String nam, String age, String dOB, String address, String phno) {
		super();
		this.id = id;
		this.name = nam;
		this.age = age;
		DOB = dOB;
		Address = address;
		Phno = phno;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	private String name;
	private String age;
	private String DOB;
	private String Address;

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getDOB() {
		return DOB;
	}
	public void setDOB(String dOB) {
		DOB = dOB;
	}
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		Address = address;
	}
	public String getPhno() {
		return Phno;
	}
	public void setPhno(String phno) {
		Phno = phno;
	}
	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", age=" + age + ", DOB=" + DOB + ", Address=" + Address
				+ ", Phno=" + Phno + "]";
	}
	private String Phno;
	
abstract double CalcuAmount();
abstract void DisplayPolicy();

}


class General extends Customer{
	private double amount; 

	public General(String id,String name, String age, String dOB, String address, String phno,double am) {
		super(id,name, age, dOB, address, phno);
		// TODO Auto-generated constructor stub
		this.amount=am;
	}

	@Override
	double CalcuAmount() {
		// TODO Auto-generated method stub
		return amount+(amount*0.15);
	}

	@Override
	void DisplayPolicy() {
		// TODO Auto-generated method stub
		System.out.println("\n");
		System.out.println("General policy");
		System.out.println("Customer ID: "+getId());
		System.out.println("Customer Name: "+getName());
		System.out.println("Customer Age: "+getAge());
		System.out.println("Customer DOB: "+getDOB());
		System.out.println("Customer Address: "+getAddress());
		System.out.println("Customer Phno: "+getPhno());
		System.out.println("Cost : "+amount);
		System.out.println("Total Amount  for General policy = "+CalcuAmount());
		System.out.println("\n");
		
	}
	
}

class premium extends Customer{
	
	private double amount;
	
	private boolean vip_pack;
	
	public premium(String id, String name, String age, String dOB, String address, String phno,double am,boolean pre) {
		super(id, name, age, dOB, address, phno);
		this.amount=am;
		this.vip_pack=pre;
		// TODO Auto-generated constructor stub
	}

	@Override
	double CalcuAmount() {
		// TODO Auto-generated method stub
		double netpay = 0;
		if(vip_pack==true) {
			netpay=amount+((amount*20)+1000);
		}
		else {
			netpay=amount+((amount*20)+500);
		}
		
		return netpay;
	}

	@Override
	void DisplayPolicy() {
		// TODO Auto-generated method stub
		System.out.println("\n");
		System.out.println("Premium policy");
		System.out.println("Customer ID: "+getId());
		System.out.println("Customer Name: "+getName());
		System.out.println("Customer Age: "+getAge());
		System.out.println("Customer DOB: "+getDOB());
		System.out.println("Customer Address: "+getAddress());
		System.out.println("Customer Phno: "+getPhno());
		System.out.println("Cost : "+amount);
		System.out.println("VIP pack : "+vip_pack);
		System.out.println("Total Amount  for General policy = "+CalcuAmount());
		System.out.println("\n");
		
	}
	
}



class PolicyManagementst{
	ArrayList<Customer> members =new ArrayList<>();
	
	public void add(Customer c) {
		members.add(c);
		System.out.println("Policy Applied Successfully...");
	}
	public void display() {
		for(Customer i : members) {
			i.DisplayPolicy();
		}
	}
	  public void update(String id, Scanner sc) {
	        for (Customer i : members) {
	            if (i.getId().equals(id)) {
	                System.out.print("Enter new Customer Name: ");
	                i.setName(sc.next());
	                System.out.print("Enter new Customer Age: ");
	                i.setAge(sc.next());
	                System.out.print("Enter new Customer DOB: ");
	                i.setDOB(sc.next());
	                System.out.print("Enter new Customer Address ");
	                i.setAddress(sc.next());
	                System.out.print("Enter new Customer Phno: ");
	                i.setPhno(sc.next());
	                System.out.println("Policy Updated Successfully!");
	                return;
	            }
	        }
	        System.out.println("Policy not found!");
	    }
	  
	    public void delete(String id) {
	    	Iterator<Customer> itr = members.iterator();
	    	while (itr.hasNext()) {
	            Customer policy = itr.next();
	            if (policy.getId().equals(id)) {
	                itr.remove(); 
	                System.out.println("Deleted Successfully");
	                return;
	            }
	    }
	    	System.out.println("Not fount...");
	    	
	    	
	    }
}

