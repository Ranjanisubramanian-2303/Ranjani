package operators;

public class Operator {
	public static void main(String[] args) {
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
		
		int m=45;
		//System.out.println(m+=5);
		//System.out.println(m-=5);
		//System.out.println(m*=5);
		System.out.println(m/=5);
		
		int e=23;
		int d=3;
		System.out.println("and");
		System.out.println(e==23 && d<=3);
		System.out.println(e==23 && d>3);
		System.out.println(e==3 && d<3);
		System.out.println(e==3 && d>3);
		
		System.out.println("or");
		System.out.println(e==23 || d<=3);
		System.out.println(e==23 || d>3);
		System.out.println(e==3 || d<=3);
		System.out.println(e==3 || d>3);
		
		System.out.println("Not");
		System.out.println(e==3);
		System.out.println(e!=3);
	}

}
