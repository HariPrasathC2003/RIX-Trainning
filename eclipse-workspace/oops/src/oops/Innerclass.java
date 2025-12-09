package oops;

 class X{
	void outer() {
		System.out.println("Hi");
	}
	class Y{
		void inner() {
			outer();
			System.out.println("Hello");
		}
	}
}

public class Innerclass {

	public static void main(String[] args) {

		X x=new X();
		X.Y y=x.new Y();
		y.inner();
	}

}
