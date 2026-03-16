package loops;

public class l2 extends L1 {
	public static void main (String[] args) {
		int a=2;
		int b=3;
		int c=10;
		if(a<b && a<c) {
			System.out.println("a is smaller");
		}
		else if(b<a && b<c) {
			System.out.println("b is smaller");
		}
		else {
			System.out.println("c is smaller");
		}
	}

}
