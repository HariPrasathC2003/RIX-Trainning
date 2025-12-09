package oops;


abstract class HeadOffice{
	abstract void verify();
	void issue() {
		System.out.println("Pass");
	}
}
class ChennaiOffice extends HeadOffice{

	@Override
	void verify() {
		// TODO Auto-generated method stub
		System.out.println("verify with Aadhaar");
		
	}
	
}

class VnrOffice extends HeadOffice{

	@Override
	void verify() {
		// TODO Auto-generated method stub
		System.out.println("Verify wuth Voter ID");
		
	}
	
}


public class AbstractDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HeadOffice p1 =new ChennaiOffice();
		p1.verify();
		p1.issue();
		VnrOffice p2 =new VnrOffice();
		p2.verify();
		p2.issue();

	}

}
