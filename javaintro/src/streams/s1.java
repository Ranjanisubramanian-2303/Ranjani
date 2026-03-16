package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class s1 {
public static void main(String[] args) {
	List<Integer> l= Arrays.asList(23,1,25,26);
	System.out.println(l);
	List<Integer> result = l.stream().map(x-> x-2).collect(Collectors.toList());
	System.out.println(result);
	List<Integer> result1 = l.stream().filter(x-> x<2).collect(Collectors.toList());
	System.out.println(result1);
	List<Integer> result2 = l.stream().sorted().collect(Collectors.toList());
	System.out.println(result2);
	int addition = l.stream().filter(x-> x%2!=0).reduce(0,(ans,i)-> ans+i);
	System.out.println(addition);
}
}
