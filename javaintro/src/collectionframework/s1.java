package collectionframework;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class s1 {
public static void main(String[] args) {
	TreeSet<Integer> t= new TreeSet<>();
	t.add(10);
	t.add(20);
	t.add(30);
	System.out.println(t);
	
	LinkedHashSet<Integer> t1= new LinkedHashSet<>();
	t1.add(10);
	t1.add(20);
	t1.add(30);
	System.out.println(t1);
	HashSet<Integer> t2= new HashSet<>();
	t2.add(10);
	t2.add(20);
	t2.add(30);
	System.out.println(t2);
	
	LinkedHashSet<String> t3= new LinkedHashSet<>();
	t3.add("I");
	t3.add("am");
	t3.add("hi");
	System.out.println(t3);
	t3.remove("hi");
	System.out.println(t3);
	for (String x:t3) {
		System.out.println(x);
	}
	
	
	}

}
