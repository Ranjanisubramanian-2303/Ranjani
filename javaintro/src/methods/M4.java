package methods;

public class M4 {
public static void main(String[] args) {
	M4 object = new M4();
	object.square();
	object.rec();
	System.out.println(object.age());
	System.out.println(object.weight());
	System.out.println(object.average());
	System.out.println(object.name());
	System.out.println(object.initial());
	System.out.println(object.results());
}
public void square()
{
	int a=19;
	System.out.println("area is "+a*a);
}
private void rec() {
	int l=10;
	int b=10;
	System.out.println("rec is "+l*b);
}
public int age()
{
	int b=89;
	return b;
}
public double weight() 
{
	double c=54.5;
	return c;
}
public float average() {
	float d=3.4f;
	float e=5.6f;
	return (d+e)/2;
}
public String name() {
	String n="Ranjani";
	return n;
	
}
public char initial() {
	char i='S';
	return i;
}
public boolean results() {
	return true;
}
}
