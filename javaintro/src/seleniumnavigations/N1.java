package seleniumnavigations;

import org.openqa.selenium.chrome.ChromeDriver;

public class N1 {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver ob=new ChromeDriver();
	ob.get("https://www.google.com/");
	Thread.sleep(4000);
	ob.findElementByLinkText("Images").click();
	Thread.sleep(4000);
	ob.navigate().back();
	Thread.sleep(4000);
	ob.navigate().forward();
	Thread.sleep(4000);
}
}
