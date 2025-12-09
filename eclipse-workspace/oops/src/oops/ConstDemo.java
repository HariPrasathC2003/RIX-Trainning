package oops;
//final class Vehicle // it can not be inherited // or extended
class Vehicle{
	public Vehicle(){
		System.out.println("Constructor form Super class");
		
	}
	public Vehicle(String type) {
		System.out.println(type);
	}

	void sayHi() {
		System.out.println("Hai");
	}
}

class Bus extends Vehicle{
	public Bus() {

		//super("Suv"); //super() constructor is used to call immediate Super class constructor
		super.sayHi();//super keyword used do call base class variable and method
		System.out.println("Constructor form child");
	}
}

public class ConstDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bus b1 =new Bus();

	}

}
