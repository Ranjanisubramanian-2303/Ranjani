package exceptionhandling;

import java.util.Scanner;

public class e2 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter age");
	int age=s.nextInt();
	if(age>18) {
		System.out.println("Major");
	}
	else {
		throw new ArithmeticException("minor");
	}
	
}
}
