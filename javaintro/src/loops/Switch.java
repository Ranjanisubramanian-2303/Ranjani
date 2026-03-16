package loops;

import methods.M2;

public class Switch extends l3 {
	public static void main(String[] args) {
		String Vegetables= "Rich Gourd";
		switch(Vegetables)
		{
		case "carrot":
			System.out.println("carrot");
			break;
		case "Beetroot":
			System.out.println("Beetroot");
			break;
		case "Rich Gourd":
			System.out.println("Rich Gourd");
			break;
		default:
			System.out.println("No match");
		}
		M2.avg();
	}

}
