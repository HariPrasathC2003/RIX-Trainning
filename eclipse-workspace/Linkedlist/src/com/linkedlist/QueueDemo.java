package com.linkedlist;
import java.util.*;
public class QueueDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue<String> q=new LinkedList<>();
		q.add("Hari");
		q.add("zap");
		q.offer("mak");
		System.out.println(q.element());
		System.out.println(q.peek());
		System.out.println(q.poll());
		System.out.println(q.isEmpty());
		System.out.println(q.remove());
		
		Queue<Integer> q1=new PriorityQueue<>(Comparator.reverseOrder());
		q1.add(2);
		q1.add(9);
		q1.add(4);
		q1.offer(8);
		while(!q1.isEmpty()) {
			System.out.println(q1.poll());
			
			
		}
		Queue<String> q2=new LinkedList<>();
		System.out.println(q2.remove());
		Stack <Integer>s1 =new Stack<>();
		//System.out.println(s1.peek());		
		
	}

}


//
//✅ 1. add(E e)
//Purpose: Inserts the specified element into the queue.
//Behavior on failure:
//If the queue cannot accept more elements (e.g., a bounded queue is full), add() throws an IllegalStateException.
//Return type:
//Returns true if the element was added successfully.
//Use case:
//When you are sure the queue has capacity and you want an exception if it doesn’t.
//✅ 2. offer(E e)
//Purpose: Inserts the specified element into the queue.
//Behavior on failure:
//If the queue is full, offer() returns false instead of throwing an exception.
//Return type:
//Returns true if the element was added successfully, false otherwise.
//Use case:
//When you want a safe insertion without exceptions (especially for bounded queues).
//
//✅ 1. peek()
//Purpose: Retrieves (views) the head of the queue without removing it.
//Return:
//Returns null if the queue is empty.
//Safe to use: Yes, because it doesn’t throw an exception on empty queue.
//✅ 2. element()
//Purpose: Retrieves (views) the head of the queue without removing it.
//Return:
//Throws NoSuchElementException if the queue is empty.
//Difference from peek(): element() is stricter; it throws an exception instead of returning null.
//✅ 3. poll()
//Purpose: Retrieves and removes the head of the queue.
//Return:
//Returns null if the queue is empty.
//Safe to use: Yes, because it doesn’t throw an exception on empty queue.
//✅ 4. remove()
//Purpose: Retrieves and removes the head of the queue.
//Return:
//Throws NoSuchElementException if the queue is empty.
//Difference from poll(): remove() is stricter; it throws an exception instead of returning null.