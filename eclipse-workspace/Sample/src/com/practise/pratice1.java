package com.practise;

class Employee1{
	public int getEmpno() {
		return empno;
	}
	public void setEmpno(int empno) {
		this.empno = empno;
	}
	public String getEmpname() {
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	public long getSalary() {
		return salary;
	}
	public void setSalary(long salary) {
		this.salary = salary;
	}
	private int empno;
	private String empname;
	private long salary;
}

public class pratice1 {
	public static void main(String [] args) {
		
		Employee1 e1 =new Employee1();
		e1.setEmpno(1);
		e1.setEmpname("hari");
		e1.setSalary(5000);
	}

}
