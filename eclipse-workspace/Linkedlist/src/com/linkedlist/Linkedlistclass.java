package com.linkedlist;

import java.util.*;
public class Linkedlistclass {
	public static void main(String [] args) {
		LinkedList<String>l =new LinkedList<>();
		l.add("three");
		l.add(0,"two");
		l.addFirst("one");
		l.addLast("four");

		System.out.println(l);
		System.out.println(l.get(2));
		System.out.println(l.getFirst());
		System.out.println(l.getLast());
		System.out.println(l.contains("one"));
		System.out.println(l.indexOf("three"));
		
		int arr[] = {3,4,2,1,5,7,8,9,11,45,23,21};
		LinkedList<Integer>li =new LinkedList<>();
		for(int i : arr) {
			if(i%2!=0) {
				li.add(i);
			}
		}
		for(int i : arr) {
			if(i%2==0) {
				li.add(i);
			}
		}
		System.out.println(li);
		
		
	}

}
