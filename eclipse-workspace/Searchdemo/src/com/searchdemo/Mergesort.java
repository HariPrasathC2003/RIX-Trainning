package com.searchdemo;
import java.util.*;

public class Mergesort {
	public void divide(int arr[],int start,int end)
		{
			if(start==end)
			{
				return;
			}
			int mid=(start+end)/2;
			divide(arr,start,mid);
			divide(arr,mid+1,end);
			merge(arr,start,mid,end);
		}
		public void merge(int arr[],int start,int mid,int end)
		{
			int left[]=new int[mid-start+1];
			int right[]=new int[end-mid];
			
			int lt=start;
			int rt=mid+1;
			for(int i=0;i<left.length;i++)
			{
				left[i]=arr[lt];
				lt++;
			}
			for(int i=0;i<right.length;i++)
			{
				right[i]=arr[rt];
				rt++;
			}
			
		    int index=start;
		    int i=0;
		    int j=0;
		    while(i<left.length && j<right.length)
		    {
		    	
		    	if(left[i]<=right[j])
		    	{
		    		arr[index]=left[i];
		    		i++;
		    		
		    	}
		    	else
		    	{
		    		arr[index]=right[j];
		    		j++;
		    	}
		    	index++;
		    }
		    
		    while(i<left.length)
		    {
		    	arr[index++]=left[i++];
		    }
		    while(j<right.length)
		    {
		    	arr[index++]=right[j++];
		    }
		}
		
		public static void main(String[] args) {
			int arr[]= {3,1,2,4,1,5,2,6,4};
			Mergesort obj=new Mergesort();
			obj.divide(arr, 0, arr.length-1);
			System.out.println(Arrays.toString(arr));
		}

}

