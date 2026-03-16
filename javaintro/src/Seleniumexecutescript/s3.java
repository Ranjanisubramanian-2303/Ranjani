package Seleniumexecutescript;

import org.openqa.selenium.chrome.ChromeDriver;

public class s3 {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob=new ChromeDriver();
		ob.get("https://www.letskodeit.com/practice");
		//Vertical Scroller: x value should be declared
		
		/*ob.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		Thread.sleep(3000);

		ob.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		Thread.sleep(3000);*/
		
		// need to scroll upto certain length
		ob.executeScript("window.scrollBy(0,400)");
		Thread.sleep(3000);

		ob.executeScript("window.scrollBy(0,-400)");
		Thread.sleep(3000);
		ob.quit();
		
	}
}
