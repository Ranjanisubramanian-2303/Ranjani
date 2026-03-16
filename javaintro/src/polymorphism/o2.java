package polymorphism;

public class o2 {
	public static void main(String[] args) {
		o2 ob=new o2();
		ob.area();
		ob.area(3);
		ob.area(4.5);
		ob.area(3,10.2);

	}
public void area() {
		System.out.println("static method");
	}
public void area(int s) {
		System.out.println("Area of Square is "+s*s);
	}
public void area(double s) {
		System.out.println("Area of circle is "+3.14*s*s);
	}
public void area(int s, double b) {
		System.out.println("Area of rectangle is "+ s*b);
	}
}
