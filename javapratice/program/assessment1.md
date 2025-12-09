##### Program 1

##### 

##### package com.practise;

##### 

##### public class Pratice {

##### 

##### &nbsp;	public static void main(String\[] args) {

##### &nbsp;		// TODO Auto-generated method stub

##### &nbsp;		int \[] arr = {1,2,3};

##### &nbsp;		for(int i=arr.length-1;i>=0;i--) {

##### &nbsp;			System.out.print(arr\[i]);

##### &nbsp;			

##### &nbsp;		}

##### 

##### &nbsp;	}

##### 

##### }

##### 

##### Program 2

##### 

##### package com.practise;

##### 

##### public class Pratice {

##### 

##### &nbsp;	public static void main(String\[] args) {

##### &nbsp;		// TODO Auto-generated method stub

##### &nbsp;		int max =0;

##### &nbsp;		int \[] arr = {1,2,3};

##### &nbsp;		for(int i=0;i<arr.length;i++) {

##### &nbsp;			if(max<arr\[i]) {

##### &nbsp;				max=arr\[i];

##### &nbsp;			}

##### &nbsp;			

##### &nbsp;		}

##### &nbsp;		System.out.println(max);

##### 

##### &nbsp;	}

##### 

##### }

##### 

##### Program 3

##### 

##### package com.practise;

##### import java.util.\*;

##### public class Pratice {

##### 

##### &nbsp;	public static void main(String\[] args) {

##### &nbsp;		// TODO Auto-generated method stub

##### &nbsp;		int max =0;

##### &nbsp;		int \[] arr1 = {1,2,3};

##### &nbsp;		int \[] arr2= {2,3,4};

##### &nbsp;		HashSet<Integer>s =new HashSet<Integer>();

##### &nbsp;		for(int i :arr1) {

##### &nbsp;			s.add(i);

##### &nbsp;		}

##### &nbsp;		for(int i :arr2) {

##### &nbsp;			s.add(i);

##### &nbsp;		}

##### &nbsp;		System.out.print(s);

##### &nbsp;	}

##### 

##### }

##### 

##### Program 4

##### package com.practise;

##### import java.util.\*;

##### public class Pratice {

##### 

##### &nbsp;	public static void main(String\[] args) {

##### &nbsp;		// TODO Auto-generated method stub

##### &nbsp;		int \[] arr1 = {1,3,2};

##### &nbsp;		int \[] ct = new int\[128];

##### &nbsp;		for(int i : arr1) {

##### &nbsp;			ct\[i]++;

##### &nbsp;		}

##### &nbsp;		for(int i=0; i<ct.length;i++) {

##### &nbsp;			if(ct\[i]>0) {

##### &nbsp;				System.out.println(i);

##### &nbsp;			}

##### &nbsp;		}

##### &nbsp;	}

##### 

##### }

##### 

##### 

##### Program 5





##### 

##### Program 6

##### 

##### package com.practise;

##### 

##### import java.util.Arrays;

##### import java.util.\*;

##### 

##### 

##### public class Pratice {

##### 

##### &nbsp;	public static void main(String\[] args) {

##### &nbsp;		// TODO Auto-generated method stub

##### &nbsp;		int \[] arr = {1,2,3,4,5,6,7};

##### &nbsp;		Scanner sc =new Scanner(System.in);

##### &nbsp;		System.out.println("Enter the k th term : ");

##### &nbsp;				

##### &nbsp;		int k=sc.nextInt();

##### &nbsp;		Arrays.sort(arr);

##### &nbsp;		System.out.println(arr\[arr.length-k]);

##### &nbsp;	}

##### 

##### }

##### 

##### Program 7

##### 

##### Program 8

##### package com.practise;

##### package com.practise;

##### 

##### import java.util.Arrays;

##### import java.util.\*;

##### 

##### public class Pratice {

##### 

##### &nbsp;	public static void main(String\[] args) {

##### &nbsp;		// TODO Auto-generated method stub

##### &nbsp;		int \[] arr = {1,22,3,55,2,4,3};

##### &nbsp;		int first =-1;

##### &nbsp;		int sec =-1;

##### &nbsp;		for(int i=0;i<arr.length;i++) {

##### &nbsp;			if(arr\[i]>first) {

##### &nbsp;				sec=first;

##### &nbsp;				first=arr\[i];

##### &nbsp;			}

##### &nbsp;			else if(arr\[i]>sec \&\& first != arr\[i]) {

##### &nbsp;				sec=arr\[i];

##### &nbsp;			}

##### &nbsp;		}

##### &nbsp;		System.out.println(sec);

##### &nbsp;	

##### &nbsp;	}

##### 

##### }

##### 

##### 

##### Program 9

##### 

##### package com.practise;

##### 

##### import java.util.Arrays;

##### import java.util.\*;

##### 

##### public class Pratice {

##### 

##### &nbsp;	public static void main(String\[] args) {

##### &nbsp;		// TODO Auto-generated method stub

##### &nbsp;		int \[] arr = {1,0,3,0,0,4,2};

##### &nbsp;		int index=0;

##### &nbsp;		for(int i=0 ;i<arr.length;i++) {

##### &nbsp;			if(arr\[i]!=0) {

##### &nbsp;				arr\[index]=arr\[i];

##### &nbsp;				index++;

##### &nbsp;			}

##### &nbsp;		}

##### &nbsp;		while (index<arr.length) {

##### &nbsp;			arr\[index]=0;

##### &nbsp;			index++;

##### &nbsp;		}

##### &nbsp;		for(int i : arr) {

##### &nbsp;			System.out.println(i);

##### &nbsp;		}

##### &nbsp;	

##### &nbsp;	}

##### 

##### }

##### 

##### Program 10

##### 

##### 

##### package com.practise;

##### 

##### import java.util.Arrays;

##### import java.util.\*;

##### 

##### public class Pratice {

##### 

##### &nbsp;	public static void main(String\[] args) {

##### &nbsp;		// TODO Auto-generated method stub

##### &nbsp;		int \[] arr = {1,2,3,5};

##### &nbsp;		int total =0;

##### &nbsp;		for(int i: arr) {

##### &nbsp;			total+=i;

##### &nbsp;		}

##### &nbsp;		int n = arr.length+1;

##### &nbsp;		int flu =n\*(n+1)/2;

##### &nbsp;		int res = flu-total;

##### &nbsp;		System.out.println(res);

##### &nbsp;		

##### &nbsp;		

##### &nbsp;	

##### &nbsp;	}

##### 

##### }

##### Program 11

##### 

##### package com.practise;

##### 

##### import java.util.Arrays;

##### import java.util.\*;

##### 

##### public class Pratice {

##### 

##### &nbsp;	public static void main(String\[] args) {

##### &nbsp;		// TODO Auto-generated method stub

##### &nbsp;		

##### &nbsp;	for (int i = k; i < arr.length; i++) {

##### &nbsp;           System.out.print(arr\[i] + " ");

##### &nbsp;       }

##### &nbsp;       for (int i = 0; i < k; i++) {

##### &nbsp;           System.out.print(arr\[i] + " ");

##### &nbsp;       }

##### 

##### }

##### }

##### 

##### 

##### 

##### 

##### 

##### 

