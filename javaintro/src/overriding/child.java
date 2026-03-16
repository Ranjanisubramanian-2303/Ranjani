package overriding;

public class child extends parent {
public static void main(String[] args) {
	parent p=new parent();
	p.area();
	child c= new child();
	c.area();
}
public void area() {
	int l=3;
	int b=4;
	System.out.println("Area of rectangle is "+l*b);
}

}
