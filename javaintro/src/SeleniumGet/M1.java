package SeleniumGet;

import org.openqa.selenium.chrome.ChromeDriver;

public class M1 {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver ob=new ChromeDriver();
	ob.get("https://www.google.com");
	//Title of the website
	System.out.println(ob.getTitle());
	//url of the website
	System.out.println(ob.getCurrentUrl());
	//size 
	System.out.println(ob.manage().window().getSize());
	//position 
	System.out.println(ob.manage().window().getPosition());
	//Browser Details
	System.out.println(ob.getCapabilities());
	Thread.sleep(4000);
	ob.quit();
}
}
