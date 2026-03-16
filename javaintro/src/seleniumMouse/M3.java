package seleniumMouse;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class M3 {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob=new ChromeDriver();
		ob.get("https://jqueryui.com/slider/");
		
		//Drag and drop by
		ob.switchTo().frame(0);
		Actions ac = new Actions(ob);
		WebElement e = ob.findElementById("slider");
		ac.dragAndDropBy(e, 20, 0).build().perform();
	}
}
