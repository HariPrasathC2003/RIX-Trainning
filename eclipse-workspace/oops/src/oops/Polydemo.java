package oops;

class Banks {
	void dep() {
		System.out.println("hi");
	}
}

class sbi extends Banks{
	void dep() {
		
		System.out.println("hello");
	
	}
}

public class Polydemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		sbi i =new sbi();
		i.dep();

	}

}
