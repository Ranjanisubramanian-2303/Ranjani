package seleniumlocators;

import org.openqa.selenium.chrome.ChromeDriver;

public class l1 {
public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob=new ChromeDriver();
		ob.get("https://www.google.com/");
		ob.findElementById("email").sendKeys("hi");
		ob.findElementByName("q").sendKeys("hi");
		//ob.findElementByClassName(null)
}
}
