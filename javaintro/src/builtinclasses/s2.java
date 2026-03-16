package builtinclasses;

public class s2 {
public static void main(String[] args) {
	StringBuffer n= new StringBuffer("Welcome");
	System.out.println(n.length());
	System.out.println(n.indexOf("o"));
	System.out.println(n.charAt(1));
	
	System.out.println(n.append("dude"));
	System.out.println(n.insert(1,"bye"));
	
	System.out.println(n.deleteCharAt(1));
	System.out.println(n.delete(1,3));
	
	System.out.println(n.reverse());
	System.out.println(n.reverse());
	
	System.out.println(n.substring(3,6));
	
	System.out.println(n.replace(3,6,"GGG"));
	
	System.out.println(n);
}

}
