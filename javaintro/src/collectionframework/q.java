package collectionframework;

import java.util.concurrent.ArrayBlockingQueue;

public class q {
	public static void main(String[] args) {
		ArrayBlockingQueue<String> n= new ArrayBlockingQueue<>(3);
		n.add("I");
		n.add("am");
		n.add("Ranjani");
		System.out.println(n);
		
		n.remove("I");
		System.out.println(n);
		
		System.out.println(n.peek());
		System.out.println("Wordings are : ");
		for (String x: n) {
			System.out.println(x);
		}
		
		ArrayBlockingQueue<Character> n1= new ArrayBlockingQueue<>(3);
		n1.add('G');
		n1.add('o');
		n1.add('k');
		System.out.println(n1);
		
		n1.remove('o');
		System.out.println(n1);
		
		System.out.println(n1.peek());
		for (char x1: n1) {
			System.out.println(x1);
		}
	}

}
