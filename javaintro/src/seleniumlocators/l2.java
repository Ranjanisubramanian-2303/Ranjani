package seleniumlocators;

import org.openqa.selenium.chrome.ChromeDriver;

public class l2 {
public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob=new ChromeDriver();
		ob.get("https://mycontactform.com/");
		ob.findElementByName("user").sendKeys("Dhivyakarthi123");
		ob.findElementById("pass").sendKeys("12345");
		ob.findElementByClassName("btn_log").click();
}
}
