package com.shipmentmanagementsystem;
import java.util.*;
abstract class ShipmentBookings {
	private String shipmentid;
	private String customername;
	private String orgin;
	private String destination;
	private double weight;
	private double basecharge;
	public ShipmentBookings(String shipmentid, String customername, String orgin, String destination, double weight,
			double basecharge) {
		super();
		this.shipmentid = shipmentid;
		this.customername = customername;
		this.orgin = orgin;
		this.destination = destination;
		this.weight = weight;
		this.basecharge = basecharge;
	}
	public String getShipmentid() {
		return shipmentid;
	}
	public void setShipmentid(String shipmentid) {
		this.shipmentid = shipmentid;
	}
	public String getCustomername() {
		return customername;
	}
	public void setCustomername(String customername) {
		this.customername = customername;
	}
	public String getOrgin() {
		return orgin;
	}
	public void setOrgin(String orgin) {
		this.orgin = orgin;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public double getWeight() {
		return weight;
	}
	public void setWeight(double weight) {
		this.weight = weight;
	}
	public double getBasecharge() {
		return basecharge;
	}
	public void setBasecharge(double basecharge) {
		this.basecharge = basecharge;
	}
	
	abstract double calculateCost(); 

	abstract double displayDetails();

}

class DomasticShipment extends ShipmentBookings {
	
	private String statecode;
    public DomasticShipment(String shipmentid, String customername, String orgin, String destination, double weight,
			double basecharge, String statecode ) {
		super(shipmentid, customername, orgin, destination, weight, basecharge);
		// TODO Auto-generated constructor stub
		this.statecode=statecode;
	}



	@Override
	double calculateCost() {
		// TODO Auto-generated method stub
		return getWeight()*getBasecharge();
	}

	@Override
	double displayDetails() {
		// TODO Auto-generated method stub
		System.out.println("\nDomastic Shipment Booking:");
	    System.out.println(" Shipment ID: "+ getShipmentid() );
	    System.out.println(" Customer Name : " + getCustomername());
	    System.out.println(" Orgin : " + getOrgin());
	    System.out.println(" Destination : " + getDestination());
	    System.out.println(" Weignt : " + getWeight());
	    System.out.println(" Base Charge :"+getBasecharge());
	    System.out.println(" State Code: "+statecode);
	    System.out.println("\n");
	    System.out.println(" Total cost = " + calculateCost());
	    System.out.println("\n");
		return 0;
	}
}




class InternationalShipments extends ShipmentBookings{
	
	//countryCode (String), customsFee (double) 
	private String countryCode;
	private double customsFee;
	
	public InternationalShipments(String shipmentid, String customername, String orgin, String destination,
			double weight, double basecharge, String countryCode,double customsFee) {
		super(shipmentid, customername, orgin, destination, weight, basecharge);
		// TODO Auto-generated constructor stub
		this.countryCode=countryCode;
		this.customsFee=customsFee;
	}

	@Override
	double calculateCost() {
		// TODO Auto-generated method stub
		return getWeight()*getBasecharge() +customsFee;
	}

	@Override
	double displayDetails() {
		// TODO Auto-generated method stub
		System.out.println("\nDomastic Shipment Booking:");
	    System.out.println(" Shipment ID: "+ getShipmentid() );
	    System.out.println(" Customer Name : " + getCustomername());
	    System.out.println(" Orgin : " + getOrgin());
	    System.out.println(" Destination : " + getDestination());
	    System.out.println(" Weignt : " + getWeight());
	    System.out.println(" Base Charge :"+getBasecharge());
	    System.out.println(" Country Code :"+countryCode);
	    System.out.println(" CustomsFee :\n"+customsFee+"\n");
	    System.out.println("\n");
	    System.out.println(" Total cost = " + calculateCost()+"\n");
	    System.out.println("\n");
		return 0;

	}
	
}


class ExpressShipment extends ShipmentBookings{
	
	private String  deliveryspeed;

	public ExpressShipment(String shipmentid, String customername, String orgin, String destination, double weight,
			double basecharge,String  deliveryspeed) {
		super(shipmentid, customername, orgin, destination, weight, basecharge);
		// TODO Auto-generated constructor stub
		this.deliveryspeed=deliveryspeed;
	}

	@Override
	double calculateCost() {
		// TODO Auto-generated method stub
		String s1="sameday";
		String s2 ="nextday";
		double res =getWeight()*getBasecharge() ;
		if(this.deliveryspeed.equals(s1)) {
			res+=1000;
		}
		else if(this.deliveryspeed.equals(s2)) {
			res+=500;
		}
		return res;
	}

	@Override
	double displayDetails() {
		// TODO Auto-generated method stub
		System.out.println("\nDomastic Shipment Booking:");
	    System.out.println(" Shipment ID: "+ getShipmentid() );
	    System.out.println(" Customer Name : " + getCustomername());
	    System.out.println(" Orgin : " + getOrgin());
	    System.out.println(" Destination : " + getDestination());
	    System.out.println(" Weignt : " + getWeight());
	    System.out.println(" Base Charge :"+getBasecharge());
	    System.out.println(" DeliverySpeed [sameday/nextday] :"+deliveryspeed);
	    System.out.println("\n");
	    System.out.println(" Total cost = " + calculateCost());
	    System.out.println("\n");
		return 0;
	}
	
}






class ShipmentManagementSystem {

List <ShipmentBookings> shipments=new ArrayList<>();

void add(ShipmentBookings Shipment) {
	shipments.add(Shipment);
	System.out.println("Shipment Added Successfully...\n");
}

void display() {
	for( ShipmentBookings i : shipments) {
		i.displayDetails();
	}
	
}

public void search(String id) {
    for (ShipmentBookings i : shipments) {
        if (i.getShipmentid().equals(id)) {
            i.displayDetails();
            return;
        }
    }
    System.out.println("Booking not found!\n");
}
public void update(String id, Scanner sc) {
    for (ShipmentBookings i : shipments) {
        if (i.getShipmentid().equals(id)) {
            System.out.print("Enter new Customer Name: ");
            i.setCustomername(sc.next());
            System.out.print("Enter new Orgin: ");
            i.setOrgin(sc.next());
            System.out.print("Enter new destination : ");
            i.setDestination(sc.next());
            System.out.print("Enter new Weight : ");
            i.setWeight(sc.nextDouble());
            System.out.print("Enter new Base Charge : ");
            i.setBasecharge(sc.nextDouble());
            System.out.println("Booking Updated Successfully!");
            return;
        }
    }
    System.out.println("Booking not found!");
}

public void delete(String id) {
	for (ShipmentBookings i : shipments) {
        if (i.getShipmentid().equals(id)) {
        	shipments.remove(i);
            System.out.println("Deleted Successfully \n");
        }
    }
    System.out.println("Booking not found!");
}

}















