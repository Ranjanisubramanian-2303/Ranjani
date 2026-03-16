package Seleniumexecutescript;

import org.openqa.selenium.chrome.ChromeDriver;

public class s2 {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver ob=new ChromeDriver();
	ob.get("https://www.google.com");
	
	//zoom in -> >100
	//zoom out -> <100
	//normal screen -> ==100
	ob.executeScript("document.body.style.zoom='200%'");
	Thread.sleep(4000);
	ob.executeScript("document.body.style.zoom='100%'");
	Thread.sleep(4000);
	ob.executeScript("document.body.style.zoom='25%'");
	Thread.sleep(4000);
	ob.quit();
}
}