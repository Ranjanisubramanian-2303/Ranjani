package seleniumbuttons;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class listbuttons {
		public static void main(String[] args) throws InterruptedException {
			System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			ChromeDriver ob=new ChromeDriver();
			ob.get("https://www.letskodeit.com/practice");
			
			//Create an object for select class and pass dropdown value as input
			WebElement e = ob.findElementByName("multiple-select-example");
			Select s = new Select(e);
			s.selectByIndex(2);//By Index
			Thread.sleep(4000);
			s.selectByValue("Apple"); //By Value
			Thread.sleep(4000);
			s.selectByVisibleText("Orange"); //By visible Text
			Thread.sleep(4000);
			s.deselectByValue("Peach");
		}
	}
