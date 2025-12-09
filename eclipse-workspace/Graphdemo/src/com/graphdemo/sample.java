package com.graphdemo;

import java.util.Arrays;

public class sample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr = {1,2,3,4};
		int n =arr.length;
		int k =2;
		k =k%n;
		int []  res =new  int[n];
		for(int i=0;i<n;i++) {
			res[(i+k)%n]=arr[i];
		}
		System.out.println(Arrays.toString(res));
		

	}

}
