package seleniumMouse;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class M1 {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob=new ChromeDriver();
		ob.get("https://mycontactform.com/");
		WebElement ele = ob.findElementByClassName("btn_log");
		//Creating an object for actions class and pass driver instance as input
		//click, right click, doubleclick, click and hold, Mouse hover
		Actions ac=new Actions(ob);
		//ac.click(ele).build().perform(); //to click the button
		//ac.doubleClick(ele).build().perform(); //to double click the button
		//ac.contextClick(ele).build().perform(); //to right click
		//ac.moveToElement(ele).click().build().perform(); //to mouse hover
		ac.clickAndHold(ele).build().perform();		
		Thread.sleep(4000);
		ac.release(ele).build().perform();}
}
