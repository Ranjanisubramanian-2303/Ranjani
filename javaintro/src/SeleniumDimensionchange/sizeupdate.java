//RESIZING

package SeleniumDimensionchange;


import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class sizeupdate {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver ob=new ChromeDriver();
	ob.get("https://www.google.com");
	//to change the dimension of the website, we need to pass the height and width and apply it in window
	Dimension d = new Dimension(100,300);
	ob.manage().window().setSize(d);
	
	
	
}
}
