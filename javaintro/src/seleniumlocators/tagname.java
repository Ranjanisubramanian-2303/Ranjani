package seleniumlocators;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class tagname {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver ob=new ChromeDriver();
	ob.get("https://www.google.com/");
	// it is used to collect the multiple elements
	List<WebElement> l = ob.findElementsByTagName("img");
	System.out.println("Number of images "+l.size());
	
	List<WebElement> l1 = ob.findElementsByTagName("a");
	System.out.println("Number of link "+l1.size());
	
	List<WebElement> l2 = ob.findElementsByTagName("input");
	System.out.println("Number of inputs "+l2.size());

}
}