package polymorphism;

public class o3 {
	public static void main(String[] args) {
		o3.avg();
		o3.avg(3,3);
		o3.avg(3,4.5,5);
		
	}
public static void avg() {
	System.out.println("Average of numbers");
}
public static void avg(int s, int s1) {
	System.out.println("Average of two numbers are "+(s+s1)/2);
}
public static void avg(int s, double s1, int s2) {
	System.out.println("Average of three numbers are "+(s+s1+s2)/3);
}
}