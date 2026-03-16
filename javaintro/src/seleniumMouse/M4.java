package seleniumMouse;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class M4 {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob=new ChromeDriver();
		ob.get("https://jqueryui.com/datepicker/");
		
		ob.switchTo().frame(0);
		Actions ac=new Actions (ob);
		ob.findElementById("datepicker").click();
		for(int a=0;a<4;a++)
		{
		ob.findElementByXPath("/html/body/div/div/a[2]/span").click();
		}
		//ob.findElementByXPath("/html/body/div/table/tbody/tr[2]/td[7]/a").click();
	}
}