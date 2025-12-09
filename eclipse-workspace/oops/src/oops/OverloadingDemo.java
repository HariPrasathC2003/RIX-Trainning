package oops;


class Printer{
	void print(String name) {
		System.out.println(name);
	}
	void print(String name, int price ) {
		System.out.println(name+" "+price);
	}
	void print(String name, int price , double rating) {
		System.out.println(name+" "+price+" "+rating);
	}



}

//defining multiple method with the same name and different function signature
//Function signature (no arguments , order of arguments , Type of arguments
//change of return type is not overloading

public class OverloadingDemo {

	public static void main(String[] args) {
	
		Printer p =new Printer();
		p.print("Vivo");
		p.print("Vivo",4500);
		p.print("Vivo", 4500, 4.5);

	}

}
