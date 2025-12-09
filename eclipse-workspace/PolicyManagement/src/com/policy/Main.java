package com.policy;

import java.util.*;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Welcome to Rix Policy ");
		PolicyManagementst system = new PolicyManagementst();
		Scanner sc=new Scanner(System.in);
		while(true) {
			System.out.println("\n");
			System.out.println(" 1.Apply Policy \n 2.View All Policy \n 3.Update Policy\n 4.Cancel Policy\n 5.Exit");
			System.out.println("Enter the choice");
			int userinput =sc.nextInt();
			 switch (userinput) {
             case 1:
                 System.out.println("1. General Policy");
                 System.out.println("2. Premium Policy");
                 int input = sc.nextInt();
                 System.out.println("Enter the Choice: ");
                 sc.nextLine();

                 System.out.print("Enter  Customer ID: ");
                 String id = sc.next();
                 System.out.print("Enter Customer Name: ");
                 String nm = sc.next();
                 System.out.print("Enter the Age: ");
                 String ag = sc.next();
                 System.out.print("Enter your DOB : ");
                 String d = sc.next();
                 System.out.print("Enter Address : ");
                 String ad = sc.next();
                 System.out.print("Enter Pho : ");
                 String ph = sc.next();

                 if (input == 1) {
                     System.out.print("Enter Cost: ");
                     int sd = sc.nextInt();
                     system.add(new General(id, nm, ag, d, ad,ph,sd));
                 }
                  else if (input == 2) {
                	  System.out.print("Enter Cost: ");
                      int co = sc.nextInt();
                     System.out.println("Need VIP pack [true/false]  :");
                     boolean vp=sc.nextBoolean();
                     system.add(new premium(id, nm, ag, d, ad,ph,co,vp));
                 } 
                 break;  
             case 2:
            	 system.display();
            	 break;
             case 3:
                 System.out.print("Enter Customer ID to update policy : ");
                 String updateId = sc.next();
                 system.update(updateId, sc);
                 break;
             case 4:
                 System.out.print("Enter Customer ID to delete policy : ");
                 String deleteId = sc.next();
                 system.delete(deleteId);
                 break;
             case 5:
            	 System.out.println("Exit...");
            	 System.exit(0);                                	 

			 }
		}
	}
	



	}


