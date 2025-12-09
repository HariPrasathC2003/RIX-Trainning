package oops;

class Bank{
//	Bank(){
//	System.out.println("iam ");	
//	}
	void deposit() {
		System.out.println("Deposits money");
	}
	void withdraw() {
		System.out.println("withdraw");
	}
	void d() {
		System.out.println("D");
	}
}

class Icicbank extends Bank{ //subclass , Derived , Child
	void d() {
		//super();
		System.out.println("HAppy");
	}
	
}

public class InhDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub\
	Bank i =new Bank();
		i.d();
		String s ="hari";
		
		String s2 =new String("hari");
		String s1 =new String("hari");
		System.out.println(s2==s1);
		
		
//		i.deposit();
//		i.withdraw();

	}

}
