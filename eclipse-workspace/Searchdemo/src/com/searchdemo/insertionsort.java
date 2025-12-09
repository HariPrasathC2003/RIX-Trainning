package com.searchdemo;
import java.util.*;

public class insertionsort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr [] = {34,3,6,21,67};
		for(int i =1 ;i<arr.length;i++) {
			int key = arr[i];
			int j= i-1;
			while  (j>=0 && arr[j] >key) {
				arr[j+1] =arr[j];
				j--;
			}
			arr[j+1]=key;
			System.out.println(i+" "+Arrays.toString(arr));
		}
		System.out.println(Arrays.toString(arr));
	}

}
