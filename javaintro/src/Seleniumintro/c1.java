
package Seleniumintro;

import org.openqa.selenium.chrome.ChromeDriver;

public class c1 {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver ob=new ChromeDriver();
	ob.get("https://www.google.com");//launch the site
	ob.manage().window().maximize();//to maximize the screen
	ob.navigate().refresh();//to refresh the site
	Thread.sleep(4000);//wait for seconds to close the site
	ob.quit(); //to close the site
}
}
