package com.searchdemo;

import java.util.Arrays;

public class selectionsort {
	public static void main(String [] args) {
		int arr [] = {34,3,6,21,67};
		int a = arr.length;
		for(int i =0 ;i<a;i++) {
			int m =i;
			for(int j =i+1;j<a;j++) {
				if(arr[j]<arr[m]) {
					m=j;
				}
			}
			int temp =arr[m];
			arr[m]=arr[i];
			arr[i]=temp;
		}
		System.out.println(Arrays.toString(arr));

	}

}
