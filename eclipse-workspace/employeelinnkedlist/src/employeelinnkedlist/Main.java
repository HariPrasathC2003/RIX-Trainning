package employeelinnkedlist;
import java.util.*;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Employee Management System");
		
		Employee e =new Employee();
		boolean flag =true;
		Scanner sc =new Scanner (System.in);
		do {
			System.out.println(" 1.Add employee \n 2.diaplay \n 3.Update by Employee ID \n 4.Search by Employee ID \n 5.Delete the Employee data\n 6.Sort the data\n 7.Exit");
			int userinput =sc.nextInt();
			switch (userinput) {
			case 1:
				Employee e1 =new Employee();
				System.out.println("Enter the employee ID");
				e1.setId(sc.nextInt());
				System.out.println("Enter the employee Name");
				e1.setName(sc.next());
				System.out.println("Enter the employee Department");
				e1.setDepartment(sc.next());
				System.out.println("Enter the employee Salary");
				e1.setSalary(sc.nextLong());
				String res =e.add(e1);
				System.out.println(res);
				break;
				
			case 2:
				System.out.println("Displaying Employees\n");
				e.display();
				break;
				
			case 3 :
				System.out.println("Enter the employee ID\n");
				int id =sc.nextInt();
				String u=e.updatabyid(id);
				System.out.println(u==null?"Data not exist":u);
				
			case 4:
				System.out.println("Enter the employee ID");
				int search =sc.nextInt();
				String present =e.searchbyid(search);
				System.out.println(present ==null?"Data not found...":"Data found... \n"+present);
				
			case 5:
				System.out.println("Enter the employee ID\n");
				int remove =sc.nextInt();
				String delete=e.deletebyid(remove);
				System.out.println(delete==null?"Data not exist":"Data Removed.."+delete);
			case 6:
				System.out.println("Sort the data by \n 1.By Id \n2.By Name");
				int choice =sc.nextInt();
				if(choice ==1) {
					e.sortbyid();
				}
				else if(choice ==2) {
					e.sortbyname();
				}
				
			case 7:
				flag=false;
				break;
				
				
			}
			
					
			
			
	
		}while(flag==true);
		
		

	}

}
