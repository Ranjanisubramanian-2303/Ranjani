package seleniumbuttons;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob=new ChromeDriver();
		ob.get("https://www.letskodeit.com/practice");
		
		//Create an object for select class and pass dropdown value as input
		WebElement e = ob.findElementById("carselect");
		Select s = new Select(e);
		//s.selectByIndex(2); //By Index
		//s.selectByValue("honda"); //By Value
		s.selectByVisibleText("Benz"); //By visible Text
	}
}
