package polymorphism;

public class co1 {
	public static void main(String[] args) {
		new co1();
		new co1(3);
		new co1(4.5);
		new co1(3,10.2);

	}
	public co1() {
		System.out.println("static method");
	}
	public co1(int s) {
		System.out.println("Area of Square is "+s*s);
	}
	public co1(double s) {
		System.out.println("Area of circle is "+3.14*s*s);
	}
	public co1(int s, double b) {
		System.out.println("Area of rectangle is "+ s*b);
	}
}
