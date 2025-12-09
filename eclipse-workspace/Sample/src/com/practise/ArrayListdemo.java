package com.practise;
import java.util.*;

public class ArrayListdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList lis =new ArrayList();//creating an array list(RAW type)
		lis.add("Hari");//add in the element
		lis.add(1,100);// add at specific position
		
		ArrayList lis2 =new ArrayList();
		lis2.add("zap");
		lis2.add(200);
		
		//lis.add(lis2); // add another collection
		lis.addAll(0,lis2); // add collection with specific position without []
		System.out.print(lis);
		
		System.out.println();
		
		//lis2.clear();
		System.out.println(lis.contains("Hari"));
		System.out.println(lis.get(0));
		lis.set(0,"Mak");
		
		for(int i=0;i<lis.size();i++) {
			System.out.print(lis.get(i));
		}
		System.out.println();
		for(Object obj:lis) {
			System.out.println(obj);
		}
		//System.out.print(lis);
		
		
		String [] f = {"apple","orange","kiwi"};
        ArrayList<String> list = new ArrayList<>(Arrays.asList(f));
        for(int i=list.size()-1;i>0;i--) {
			System.out.print(" "+list.get(i));
		}
        
        

        ArrayList nums = new ArrayList();
        ArrayList<Integer> nu=new ArrayList<>();
        nums.add(10);
        nums.add(12);
        int sum =0;
        for(int i=0;i<nums.size();i++) {
        	int a = (int)nums.get(i);
        	sum+=a;
        }
		System.out.print(sum);
		//sum=sum+Integer.parseInt(obj.toString());
		//sum =sum+Integer.parseInt(obj+"");
		
		
		

	}

}
