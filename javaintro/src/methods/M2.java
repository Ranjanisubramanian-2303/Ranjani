package methods;

public class M2 {
	public static void main(String[] args) {
		M2.avg();
		M2.square();
		System.out.println("Addition is "+ M2.add());
		System.out.println("Addition is "+ M2.addition());
		System.out.println("Subtraction is "+ M2.sub());
		System.out.println (M2.wish());
		System.out.println (M2.weight());
		System.out.println (M2.initial());
		
	}
	public static String wish() {
		return "hi";
	}
	public static boolean weight() {
		return true;
	}
	public static char initial() {
		return 's';
	}
	public static void avg()
	{
		int a=10;
		int b=30;
		System.out.println("Average of two numbers is "+ (a+b)/2);
	}
	private static void square() {
		int square=5;
		System.out.println("Area of square is "+ square*square);
		
	}
	public static int add() {
		int a=2;
		int b=22;
		return a+b;
	}
	public static double addition() {
		double c=4.5;
		double d=65.7;
		return c+d;
		
	}
	public static float sub() {
		float e=788.3f;
		float f=88.5f;
		return e-f;
	}
}
