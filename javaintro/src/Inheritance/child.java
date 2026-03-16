package Inheritance;

public class child extends parent {
public static void main(String[] args) {
	child.cs();
	child c=new child();
	c.cn();
	child.ps();
	c.pn();
	
}
public static void cs() {
	System.out.println("Child Class Static Method");
}
public static void cn() {
	System.out.println("Child Class Nonstatic Method");
}
}
