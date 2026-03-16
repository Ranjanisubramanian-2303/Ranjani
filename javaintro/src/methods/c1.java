package methods;

public class c1 {
public static void main(String[] args) {
    new c1();
    new c1(3.4);
}
public c1() {
	int a=5;
	int b=6;
	System.out.println("subtraction of two numbers are "+(b-a));
}
public c1(double s) {
	System.out.println("area is "+s*s);
}
}