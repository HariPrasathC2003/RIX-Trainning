package oops;

interface HeadOf{
	String id ="P001";
	void verify();
	void issue();
	void reissue();
}
abstract class AirLine{
	abstract void validate();
}


interface Mul extends HeadOf{

}



class ChennaiOf extends AirLine implements HeadOf{

	@Override
	public void verify() {
		// TODO Auto-generated method stub
		//id="P002"; we can't modify it because it is in final 
		System.out.println(id);
		System.out.println("Verify Aadhaar");
		
	}

	@Override
	public void issue() {
		// TODO Auto-generated method stub
		System.out.println("Issue passport");
	}

	@Override
	public void reissue() {
		// TODO Auto-generated method stub
		System.out.println("RE issue the passport");
		
	}

	@Override
	public void validate() {
		// TODO Auto-generated method stub
		
	}
	
}

public class InterfaceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HeadOf p =new ChennaiOf();
		p.verify();
		p.issue();
		p.reissue();

	}

}
