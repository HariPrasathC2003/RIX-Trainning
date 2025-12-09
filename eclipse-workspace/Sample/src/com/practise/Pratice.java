package com.practise;

import java.util.Arrays;

import java.util.*;


public class Pratice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String [] s = {"eat","tea","tan","ate","nat","bat"};
		System.out.print("[");
		for(int i=0;i<s.length;i++) {
			if(s[i]==" ") {
				continue;
			}
			System.out.print("[");
			System.out.print(s[i]);
			for(int j =i+1 ;j<s.length;j++) {
				if(anagram(s[i],s[j])) {
					System.out.print(","+s[j]);
					s[j]=" ";
					
				}
			}
			System.out.print("]");
			if(i<s.length-1) {
				System.out.print(",");
			}
		}
		
		System.out.print("]");
	}

public static boolean anagram(String s1 , String s2) {
	char [] c1 = s1.toCharArray();
	char [] c2 = s2.toCharArray();
	Arrays.sort(c1);
	Arrays.sort(c2);
	return Arrays.equals(c1, c2);
	
}
	
}
