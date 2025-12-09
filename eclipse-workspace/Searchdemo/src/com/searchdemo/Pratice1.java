package com.searchdemo;
import java.util.*;

public class Pratice1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);



               LinkedList<Integer> queue = new LinkedList<>();

               System.out.println("Enter the number of customers:");
               int n = sc.nextInt();

               System.out.println("Enter the capacity of the queue:");
                      int capacity = sc.nextInt();

               System.out.println("Enter customer IDs:");
               for (int i = 0; i < n; i++) {
                   int x = sc.nextInt();

                   if (queue.size() == capacity) {
                       System.out.println("Queue Overflow Error");
                   }

                   queue.addLast(x);
                  
               }

           }
}