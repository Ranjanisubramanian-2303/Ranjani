package methods;

public class M5 extends M4 {
public static void main(String[] args) 
{
	M5 object= new M5();
	object.details("Ranjani", 26);
	System.out.println(object.square(5));
	System.out.println(object.height(5.5));
	System.out.println(object.quote("bye"));
}
public void details(String n, int age)
{
	System.out.println("Name is "+n);
	System.out.println("age is "+age);}
public int square(int s) {
	return (4*s);
}
public double height(double h) {
	return h;
}
public String quote(String k) {
	return k;
}
}
