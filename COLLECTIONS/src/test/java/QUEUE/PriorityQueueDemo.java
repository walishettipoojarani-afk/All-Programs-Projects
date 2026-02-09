package QUEUE;

import java.util.PriorityQueue;

public class PriorityQueueDemo {

	public static void main(String[] args) 
	{
		PriorityQueue<Integer> q = new PriorityQueue<>();
		q.add(0);
		q.add(12);
		q.add(23);
		q.add(90);
		q.add(1690);
		q.add(1904);
		q.add(9876);
		q.add(-123);
		q.add(-34567);
		System.out.println(q);
		q.offer(1234567);
		System.out.println(q); //adding values
		System.out.println("empty?? " + q.element()); //checks empty queue
		System.out.println("empty?? " + q.peek()); //checks empty queue
		System.out.println(q.remove(9876));
		System.out.println(q);
		System.out.println(q.poll()); //removes some element
		System.out.println(q);
	}

}
