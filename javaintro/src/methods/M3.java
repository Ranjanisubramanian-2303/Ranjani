package methods;

public class M3 {
public static void main(String[] args) {
	M3.details("Ranjani", 25);
	M3.details("Gokul", 27);
	System.out.println(M3.add(3, 3));
	System.out.println(M3.wish("Ranjani"));
}
public static void details (String n, int age) {
	System.out.println("Name is "+n);
	System.out.println("Age is "+age);
}
public static int add(int a, int b) {
	return a+b;
}
public static String wish(String r) {
	return r;
}
}

