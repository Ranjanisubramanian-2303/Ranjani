package polymorphism;

public class o1 {
public static void main(String[] args) {
	o1.area();
	o1.area(3);
	o1.area(4.5);
	o1.area(3,10.2);

}
public static void area() {
	System.out.println("static method");
}
public static void area(int s) {
	System.out.println("Area of Square is "+s*s);
}
public static void area(double s) {
	System.out.println("Area of circle is "+3.14*s*s);
}
public static void area(int s, double b) {
	System.out.println("Area of rectangle is "+ s*b);
}
}