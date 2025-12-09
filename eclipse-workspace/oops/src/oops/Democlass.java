package oops;

class Employee{
	//INSTANCE VARIABLES
	int empno; //DEFAULT
	String name;
	String dep;
	
	
	// FORMAL PARAMETER
	void init( int empno,String name,String dep) { //argument or parameter
		int id =1; //local variable
		this.empno=empno;
		this.name=name;
		this.dep=dep;
	}
	
	void display() {
		System.out.println(empno+" "+name+" "+dep);
	}
		
		
}


public class Democlass {
	public static void main(String [] args) {
		Employee e =new Employee();
		//Actual variable (can be variables and constants)
		e.init(0,"HAri","dev");
		e.display();
		
		
	}

}
