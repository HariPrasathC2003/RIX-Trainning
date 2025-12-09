package com.book;
import java.util.*;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("\n\t\t==== Book Management System ====");
		boolean flag =true;
		Book b =new Book();
		Scanner sc =new Scanner(System.in);
		do {
			System.out.println("\n 1.Add Book \n 2.View All Books \n 3.Search Book By ID \n 4.Update Book \n 5.Delete Book \n 6.Exit");
			System.out.println("Enter Your Choice : ");
			int userinput =sc.nextInt();
			switch(userinput) {
			case 1:
				Book b1=new Book();
				System.out.println("Enter Book ID : ");
				b1.setId(sc.nextInt());
				System.out.println("Enter Book Title : ");
				b1.setTitle(sc.next());
				System.out.println("Enter Book Author : ");
				b1.setAuthor(sc.next());
				System.out.println("Enter Book Price : ");
				b1.setPrice(sc.nextInt());
				System.out.println("Enter Book Publisher : ");
				b1.setPublisher(sc.next());
				String add =b.add(b1);
				System.out.println(add);
				break;
			case 2:
				b.Display();
				break;
				
			case 3:
				System.out.println("Enter the Book ID : ");
				int searchid = sc.nextInt();
				String found =b.searchbyid(searchid);
				System.out.println(found==null?"Book Not found!":found);
				break;
				
			case 4:
				System.out.println("Enter Book ID To Update : ");
				int updateid=sc.nextInt();
				String update=b.updatebyid(updateid);
				System.out.println(update==null?"Enter valid ID":update);
				break;
			case 5:
				System.out.println("Enter Book ID To Delete : ");
				int deleteid=sc.nextInt();
				String delete=b.deletebyid(deleteid);
				System.out.println(delete==null?"Enter valid ID":delete);
				break;
				
			case 6:
				System.out.println("Thankyou for using Book Management System...");
				flag =false;
				break;
			}
			
			
			
		}while(flag);

	}

}
