package com.linkedlist;
import java.util.*;

public class Treedemo {
	public static void main(String [] args) {
		TreeSet <Integer> tr =new TreeSet<>();
		tr.add(10);
		tr.add(6);
		tr.add(3);
		tr.add(10);
		tr.add(1);
		//tr.add(5);
		System.out.println(tr);
		System.out.println(tr.ceiling(4));
		System.out.println(tr.floor(4));
		System.out.println(tr.first());
		System.out.println(tr.last());
		System.out.println(tr.headSet(4));
		System.out.println(tr.tailSet(4));
		System.out.println(tr.contains(4));
		tr.remove(10);
		System.out.println(tr);
		tr.clear();
		System.out.println(tr);
	}

}
