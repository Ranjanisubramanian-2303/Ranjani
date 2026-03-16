package exceptionhandling;

public class e1 {
public static void main(String[] args) {
	try {
		System.out.println(10/0);
	}
	catch (ArithmeticException e){
		System.out.println("arithmetic exception");
	}
	catch (Exception e){
		System.out.println("error");
	}
	finally{
		System.out.println("always execute");
	}
}
}
