package com.employee;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub]
		Employee e= new Employee();
		boolean flag =true;
		System.out.println("Welcome Employee Management System");
		do {
			System.out.println("\n 1.Add employee \n 2.Display employee \n 3.Update employee with id \n 4.Remove employee by id \n 5.Sort employee \n 6.Search employee by id \n 7.Exit");
			Scanner sc=new Scanner(System.in);
			System.out.println("\n Enter ur choice");
			int userinput =sc.nextInt();
			switch(userinput) {
			case 1:
				Employee e1=new Employee();
				System.out.println("Add Employee");
				System.out.println("\nEnter employee id ,Name , department ,salary ");
				e1.setId(sc.nextInt());
				e1.setName(sc.next());
				e1.setDepartment(sc.next());
				e1.setSalary(sc.nextLong());
				String res =e.add(e1);
				System.out.println(res+"\n");
				
				break;
			case 2:
				System.out.println("display Employee\n");
				e.display();
				
				break;
			case 3:
				System.out.println("update Employee by id");
				Employee u=e.updatebyid(sc.nextInt());
				System.out.println(u==null?"Data Not Found":" Updated value\n"+u);
				break;
			case 4:
				System.out.println("remove Employee by id");
				String r=e.removebyid(sc.nextInt());
				System.out.println(r);
				
				break;
			case 5:
				System.out.println("Sort the employee list");
			    System.out.println("1. Sort by ID\n2. Sort by Name\n3. Sort by Salary");
			    int choice = sc.nextInt();
			    if (choice == 1) {
			        e.sortById();
			    } else if (choice == 2) {
			        e.sortByName();
			    } else if (choice == 3) {
			        e.sortBySalary();
			    } else {
			        System.out.println("Invalid choice");
			    }
			    break;
			case 6:
				System.out.println("Search by Id");
				Employee f=e.searchbyid(sc.nextInt());
				System.out.println(f==null?"Data Not Found":f);
				break;
			case 7:
				System.out.println("exit");
				flag =false;
				break;
			}
		
		}
		while(flag==true);
	}

}
