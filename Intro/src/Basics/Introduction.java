package Basics;

public class Introduction {
	public static void main(String[] args) {
		/*System.out.println("Ranjani");
		System.out.println('G');
		System.out.println(35);
		System.out.println(3.5);
		System.out.println("$%^$%");
		System.out.println("abu334");*/
		
		String n="Ranjani";
		char initial= 'S';
		int age=26;
		boolean result= true;
		double height= 5.6;
		float weight= 55.1f;
		System.out.println("Name is "+ n);
		System.out.println("Initial is "+ initial);
		System.out.println("My age is "+age);
		System.out.println("The result is"+ result);
		System.out.println("My height is "+ height);
		System.out.println("My weight is "+ weight);
		
		int a=3;
		int b=4;
		int c=5;
		System.out.println("Average of three numbers is "+ (a+b+c)/3);
		
		double heights= 4.2;
		float base=5.1f;
		System.out.println("The area of triangle is "+ 0.5*base*heights);
		
		int new1=98;
		int new2=53;
		System.out.println(new1>new2 ? "new1 is bigger" : "new2 is bigger");
		
		int age1=26;
		System.out.println(age1>18 ? "Major" : "Minor");
	}

}
