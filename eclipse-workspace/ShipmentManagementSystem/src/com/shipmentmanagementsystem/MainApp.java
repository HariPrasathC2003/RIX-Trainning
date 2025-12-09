package com.shipmentmanagementsystem;
import java.util.*;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);

		ShipmentManagementSystem system =new ShipmentManagementSystem();
		System.out.println("\n\tWelcome to Shipment Management System\n");
		while(true) {
			System.out.println(" 1.Add Shipments\n 2.View All Shipments \n 3.Search Shipment\n 4.Update Shipments\n 5.Delete Shipments\n 6.Exit");
			System.out.println("Enter the choice");
			int userinput =sc.nextInt();
			 switch (userinput) {
             case 1:
                 System.out.println("1. Domestic Shipement");
                 System.out.println("2. International Shipment");
                 System.out.println("3. Express Shipment");
                 int input = sc.nextInt();
                 System.out.println("Enter the Choice: ");
                 sc.nextLine();

                 System.out.print("Enter  Shipment ID: ");
                 String id = sc.next();
                 System.out.print("Enter Customer Name: ");
                 String nm = sc.next();
                 System.out.print("Enter the Orgin: ");
                 String or = sc.next();
                 System.out.print("Enter Destination : ");
                 String d = sc.next();
                 System.out.print("Enter Weight : ");
                 double w = sc.nextDouble();
                 System.out.print("Enter Base Charge : ");
                 double bc = sc.nextDouble();

                 if (input == 1) {
                     System.out.print("Enter StateCode: ");
                     String sd = sc.next();
                     system.add(new DomasticShipment(id, nm, or, d, w,bc,sd));
                 }
                
                  else if (input == 2) {
                     System.out.print("Enter the country code :");
                     String Cc=sc.next();
                     System.out.println("Enter the CustomerFee :");
                     double cf=sc.nextDouble();
                     system.add(new InternationalShipments(id, nm, or, d, w,bc,Cc,cf));
                  
                 } 
                 
                  else if (input == 3) {
               
                     System.out.print("Delivery Speed included (sameday/nextday): ");
                     String ds = sc.next();
                     system.add(new ExpressShipment(id, nm, or, d, w,bc,ds));
                 }
                 break;
                     
             case 2:
            	 system.display();
            	 break;
            	 
             case 3:
                 System.out.print("Enter Shipment ID to search: ");
                 String searchId = sc.next();
                 system.search(searchId);
                 break;

             case 4:
                 System.out.print("Enter Shipment ID to update: ");
                 String updateId = sc.next();
                 system.update(updateId, sc);
                 break;

             case 5:
                 System.out.print("Enter Shipment ID to delete: ");
                 String deleteId = sc.next();
                 system.delete(deleteId);
                 break;

             case 6:
            	 System.exit(0);
                   
                  	 

			 }
		}
	}
	

}
