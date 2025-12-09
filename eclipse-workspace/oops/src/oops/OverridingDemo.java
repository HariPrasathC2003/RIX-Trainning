package oops;

class A{
	 static void dep() {//method hiding
		System.out.println("Hi");
	}
}
class B extends A{
	static void dep() {
		//super.dev() =cannot call
		System.out.println("Hello");
	}
}


public class OverridingDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		B b=new B();
		b.dep();
		A.dep();

	}

}
