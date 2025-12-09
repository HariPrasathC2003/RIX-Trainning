package com.employee;
import java.util.*;
public class Employee {
	private int id;
	private String name;
	private String department;
	public int getId() {
		return id;
	}
	 LinkedList<Employee> emp = new LinkedList<>();
	
	public String add(Employee e) {
		emp.add(e);
		return "Employee Added";
	}
	public void display() {
		for (Employee e : emp) {
			System.out.println(e);
		}
	}
	public Employee searchbyid(int id) {
		for (Employee i : emp) {
			if (i.getId()==id) {
				return i;
			}
		}
		return null;
	}
	public Employee updatebyid(int id) {
		Scanner sc=new Scanner(System.in);
		for (Employee  i : emp) {
			if(i.getId()==id) {
				System.out.println("Enter the updated value ; ");
				i.setName(sc.next());
				i.setDepartment(sc.next());
				i.setSalary(sc.nextLong());
				return i;	
			}
		}
		return null;
		
	}
	
	
	// Sort by ID
    public void sortById() {
        Collections.sort(emp, Comparator.comparingInt(Employee::getId));
        System.out.println("Employees sorted by ID:");
        display();
    }

    // Sort by Name
    public void sortByName() {
        Collections.sort(emp, Comparator.comparing(Employee::getName));
        System.out.println("Employees sorted by Name:");
        display();
    }

    // Sort by Salary
    public void sortBySalary() {
        Collections.sort(emp, Comparator.comparingLong(Employee::getSalary));
        System.out.println("Employees sorted by Salary:");
        display();
    }
	
	
	
	public  String removebyid(int id) {
		
		for(Employee i : emp) {
			
			if(i.getId()==id) {
				emp.remove(i);
				return "Removed successfully";
			}
		}
		return "null";
		
	}
	public Employee() {
		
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
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public long getSalary() {
		return salary;
	}
	public void setSalary(long salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", department=" + department + ", salary=" + salary + "]";
	}
	public Employee(int id, String name, String department, long salary) {
		super();
		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
	}
	private long salary;

}
