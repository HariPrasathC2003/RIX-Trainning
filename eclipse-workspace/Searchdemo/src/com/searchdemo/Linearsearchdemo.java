package com.searchdemo;

public class Linearsearchdemo {
	
	public static boolean  bin(int [] a, int key ,int l , int r) {
	     if (l > r) {
	            return false;
	        }	
	        int mid = (l + r) / 2;

	        if (a[mid] == key) {
	            return true; // key found
	        } else if (a[mid] < key) {
	            return bin(a, key, mid + 1, r); // search in right half
	        } else {
	            return bin(a, key, l, mid - 1); // search in left half
	        }
	    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6};
        int key = 4;
        boolean found = bin(a, key, 0, a.length - 1);
        if (found) {
            System.out.println("T");
        } else {
            System.out.println("F");
        }
    }
}