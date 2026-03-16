package collectionframework;

import java.util.LinkedHashMap;
import java.util.TreeMap;

public class M1 {
public static void main(String[] args) {
	TreeMap <Integer, String> n=new TreeMap<>();
	n.put(10,"hi");
	n.put(20, "Ranjani");
	n.put(657,"Gokul");
	n.put(300,"hey");
	System.out.println(n);
	LinkedHashMap<Character, Double> n1=new LinkedHashMap<>();
	n1.put('R', 10.5);
	n1.put('A', 0.5);
	n1.put('N', 20.5);
	n1.put('R', 210.5);
	System.out.println(n1);
	
	TreeMap <Integer, String> n3=new TreeMap<>();
	n3.put(10,"hi");
	n3.put(20, "Ranjani");
	n3.put(657,"Gokul");
	n3.put(300,"hey");
	System.out.println(n3);
	n3.remove(10);
	System.out.println(n3);
	System.out.println(n3.get(657));
	System.out.println(n3.values());
	System.out.println(n3.keySet());
}
}
