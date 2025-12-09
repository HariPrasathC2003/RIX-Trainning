package oops;
class car{
	String model;
	String manufacturer;
	
	car(){//Default Constructor
		model ="City";
		manufacturer ="Honda";
		display();
		
	}
	
	car(String model ,String manufacturer){
		//this();
		this.model=model;
		this.manufacturer=manufacturer;

		display();
	
	}
	
	car(String model ,String manufacturer,int mileage){ //parameterized constructor 
		this("Civic","Honda");
		this.model=model;
		this.manufacturer=manufacturer;
		
		System.out.println(manufacturer+" "+model+" "+mileage);
	}
//	
	void display() {
		System.out.println( manufacturer+" "+model);
	}
}

public class ConstructorDemo {
	int a,b;
	
	ConstructorDemo(int a , int b){
		
		a=a;
		b=b;
		
	}
	void d() {
		System.out.println(a+b);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		car c1 =new car();
//		c1.display();
//		car c2=new car("Coper","Mini"); //constructor over loading
//		c2.display();
		//car c3=new car("Tata","Safari",100); 
		
		ConstructorDemo ob =new ConstructorDemo(1,2);
		ob.d();
		

	}

}
