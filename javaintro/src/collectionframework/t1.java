package collectionframework;

import java.util.Hashtable;

public class t1 {
public static void main(String[] args) {
	Hashtable<Integer, Float> n=new Hashtable<>();
	n.put(10, 10f);
	n.put(20, 20f);
	n.put(30, 30f);
	System.out.println(n);
	n.remove(20);
	System.out.println(n);
	System.out.println(n.get(10));
}
}
