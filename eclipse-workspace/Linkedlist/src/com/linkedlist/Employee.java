package com.linkedlist;

public class Employee {
	private int empno;
	private String empname;
	private int age;

	@Override
	public String toString() {
		return "Employee [empno=" + empno + ", empname=" + empname + ", age=" + age + "]";
	}
	public Employee(int empno, String empname, int age) {
		super();
		this.empno = empno;
		this.empname = empname;
		this.age = age;
	}


}
