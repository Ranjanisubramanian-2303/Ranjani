package abstractproblem;

public class child extends parent {
public static void main(String[] args) {
	child c=new child();
	c.area();
	c.details();
}
public void area() {
	int a=4;
	int b=6;
	System.out.println("Area of triangle is "+(1/2)*a*b);
}

}
