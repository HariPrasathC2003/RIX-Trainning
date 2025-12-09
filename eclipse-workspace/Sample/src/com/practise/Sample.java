package com.practise;
import java.util.*;



class Temp{
	public void iden(int num) {
		extracted1(num);
		extracted2(num);
	}

	private void extracted2(int num) {
		if (num==3){
			System.out.println("Three");
		}
		if (num==4){
			System.out.println("Four");
		}
	}

	private void extracted1(int num) {
		if (num==1){
			System.out.println("One");
		}
		if (num==2){
			System.out.println("Two");
		}
	}
}


public class Sample {

    public static void main(String[] args) {
    
        int[] arr = {123, 234, 456, 678, 891};
        int[] res = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            int rev = 0;
            while (num > 0) {
                int k = num % 10;
                rev = rev * 10 + k;
                num /= 10;
            }
            res[i] = rev;
        }

        for (int num : res) {
            System.out.print(num + " ");
        }
        System.out.println();
        
    }
}