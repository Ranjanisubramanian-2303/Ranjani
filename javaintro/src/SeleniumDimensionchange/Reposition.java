//PositionChange

package SeleniumDimensionchange;

import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class Reposition {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver ob=new ChromeDriver();
	ob.get("https://www.google.com");
	// to change the position of the website, we need to declare x and y values
	Point pt=new Point(100,100);
	ob.manage().window().setPosition(pt);
	
}
}
