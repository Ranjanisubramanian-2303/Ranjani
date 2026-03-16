package collectionframework;

import java.util.ArrayList;

public class c1 {
public static void main(String[] args) {
	ArrayList<Integer> n=new ArrayList<>();
	n.add(10);
	n.add(20);
	n.add(30);
	n.add(50);
	System.out.println(n);
	
	n.remove(2);
	System.out.println(n);
	
	System.out.println(n.get(2));
	
	System.out.println("Elements are : ");
	for(int x: n) {
		System.out.println(x);
	}
	
	ArrayList<String> n1=new ArrayList<>();
	n1.add("hi");
	n1.add("how");
	n1.add("are");
	n1.add("you");
	System.out.println(n1);
	
	n1.remove(2);
	System.out.println(n1);
	
	System.out.println(n1.get(2));
	System.out.println("Wordings are : ");
	for(String x1: n1) {
		System.out.println(x1);
	}
}

}
