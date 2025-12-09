package employeelinnkedlist;
import java.util.*;
class Employee {
	private int id; 
	private String name;
	private String department;
	private long salary;
	public int getId() {
		return id;
	}
	
	
	
	List<Employee> e=new LinkedList<>();

	public String add(Employee emp) {
		// TODO Auto-generated method stub
		e.add(emp);
		return "Employee added successfully\n";
		
	}
	public String updatabyid(int id) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
	
		for(Employee i : e) {
			if(i.getId()==id) {
				System.out.println("Enter the id");
				i.setId(sc.nextInt());
				System.out.println("Enter the name");
				i.setName(sc.next());
				System.out.println("Enter the department");
				i.setDepartment(sc.next());
				System.out.println("Enter the salary");
				i.setSalary(sc.nextLong());
				return "Updated Successfully ";
			}
			
		}
		return null;
		
	}
	public String searchbyid(int id) {
		// TODO Auto-generated method stub
		for(Employee i : e) {
			if(i.getId()==id) {
				System.out.println(i);
				return "";
			}
		}
		return null;
		
	}
	public String deletebyid(int id) {
		// TODO Auto-generated method stub
		for(Employee i : e) {
			if(i.getId()==id) {
				e.remove(i);
				return "";
			}
		}
		return null;
	}
	public void sortbyid() {
		Collections.sort(e,Comparator.comparingInt(Employee :: getId));
		display();
	}
	public void sortbyname() {
		Collections.sort(e,Comparator.comparing(Employee :: getName));
		display();
	}
	


	
	public void display() {
		for(Employee i : e) {
			System.out.println(i);
		}
	}
	
	
	
	
	
	
	public Employee() {
		
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public long getSalary() {
		return salary;
	}

	public void setSalary(long salary) {
		this.salary = salary;
	}

	public Employee(int id , String name ,String department ,long salary) {
		this.id=id;
		this.name=name;
		this.department=department;
		this.salary=salary;
		
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", department=" + department + ", Salary=" + salary + "]";
	}


	
}
