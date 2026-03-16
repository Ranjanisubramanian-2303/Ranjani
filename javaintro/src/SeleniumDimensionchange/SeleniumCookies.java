package SeleniumDimensionchange;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumCookies {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver ob=new ChromeDriver();
	ob.get("https://www.google.com");
	Set<Cookie> s=ob.manage().getCookies(); //to get the cookies in the site
	System.out.println("Number of cookies "+s.size()); // to print the collected cookies
	
	ob.manage().deleteAllCookies();
	Set<Cookie> s1=ob.manage().getCookies(); //to get the cookies in the site
	System.out.println("Number of cookies after deletion "+s1.size()); // to print the collected cookies
	ob.quit();
}
}
