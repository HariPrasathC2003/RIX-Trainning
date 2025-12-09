package com.linkedlist;
import java.util.*;
public class Pratice {

	public static void main(String[] args) {
//		String f = "{[]})";
//        char[] a = f.toCharArray();
//        Stack<Character> s = new Stack<>();
//
//        for (char c : a) {
//            if (c == '(' || c == '{' || c == '[') {
//                s.push(c);
//            } else if (c == ')' || c == '}' || c == ']') {
//                if (s.isEmpty()) {
//                    s.push(c);
//                } else {
//                    char top = s.peek();
//                    if ((c == ')' && top == '(') ||
//                        (c == '}' && top == '{') ||
//                        (c == ']' && top == '[')) {
//                        s.pop(); 
//                    } else {
//                        s.push(c); 
//                    }
//                }
//            }
//        }
//
//        System.out.println(s.isEmpty()); 
		
		int arr [] = {20,11,2,15};
		int res [] = new int[arr.length];
		for(int i =0 ;i<arr.length;i++) {
			res[i]=-1;
			for(int j=i+1 ;j<arr.length;j++) {
				if(arr[i]<arr[j]) {
					res[i]= arr[j];
					break;
				}
		
			}
		}
		for(int j : res) {
			System.out.print(j+" ");
		}
	}
}



