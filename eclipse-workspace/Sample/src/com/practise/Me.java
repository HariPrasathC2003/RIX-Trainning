package com.practise;
import java.util.*;

public class Me {
	public static void main(String[]args) {
		Scanner sc =new Scanner (System.in);
		
		Employee emp[]=new Employee[5];
		for(int x=0;x<5;x++) {
			System.out.println("Enter the empno , name, salary");
			int n=sc.nextInt();
			String name =sc.next();
			long s= sc.nextLong();
			emp[x]=new Employee();
			emp[x].setEmpno(n);
			emp[x].setEmpname(name);
			emp[x].setSalary(s);
		}
		for(Employee e : emp) {
			System.out.println(e.getEmpno()+" "+e.getEmpname()+" "+e.getSalary());
		}
	}

}
