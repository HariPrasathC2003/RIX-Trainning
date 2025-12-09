package employeelinnkedlist;
import java.util.*;

public class Method {
	 private LinkedList<Employee> employees = new LinkedList<>();

	    // Add employee
	    public void add(Employee e) {
	        employees.add(e);
	    }

	    // Display all employees
	    public void display() {
	        for (Employee e : employees) {
	            System.out.println(e);
	        }
	    }
}