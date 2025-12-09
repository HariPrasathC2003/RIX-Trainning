package com.searchdemo;

public class bubblesort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr = {1,45,3,6,47};
		for(int i=0 ;i<arr.length;i++) {
			for(int j=0;j<arr.length-1-i;j++) {
				if(arr[j]<arr[j+1]) {
					int tem =arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=tem;
					
				}
			}
		}
		for(int i : arr) {
			System.out.println(i);
		}

	}

}
