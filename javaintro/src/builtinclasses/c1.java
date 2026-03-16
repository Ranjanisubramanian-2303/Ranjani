package builtinclasses;

import java.util.Scanner;

public class c1 {
public static void main(String[] arg) {
	Scanner s= new Scanner(System.in);
	System.out.println("Enter the name of English Teacher");
	String name= s.nextLine();
	System.out.println("Enter the mark of English");
	int mark= s.nextInt();
	System.out.println("English Teacher name is "+ name);
	System.out.println("The mark in English is "+mark);
}
}
