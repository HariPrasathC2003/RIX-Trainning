package oops;

abstract class Shape1{
	int area;
	String color;
	abstract void calArea(int len);
	void setcolor(String color) {
		this.color=color;
	}
	
	void display() {
		System.out.println(" "+area+" "+color);
	}
	
}
class Square extends Shape1{

	@Override
	void calArea(int len) {
		// TODO Auto-generated method stub
		area=len*len;
		
	}
	
}

public class Shape {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Shape1 s =new Square();
		s.calArea(5);
		s.setcolor("red");
		s.display();

	}

}
