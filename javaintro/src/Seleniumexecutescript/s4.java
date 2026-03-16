package Seleniumexecutescript;

import org.openqa.selenium.Alert;
import org.openqa.selenium.chrome.ChromeDriver;

public class s4 {
public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob=new ChromeDriver();
		ob.get("https://www.letskodeit.com/practice");
		
		//to create alert popup/notification
		//ob.executeScript("alert('time out')"); //only ok button will be there in the alert
		ob.executeScript("window.confirm('time out')"); // okay and cancel buttons will be there on the prompt
		Thread.sleep(3000);
		//Alert a1=ob.switchTo().alert();
		//a1.accept(); //code for clicking the ok button
		//a1.dismiss(); //code for clicking cancel button
		//ob.quit();
}
}
