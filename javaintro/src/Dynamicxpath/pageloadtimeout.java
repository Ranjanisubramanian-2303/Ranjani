package Dynamicxpath;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.chrome.ChromeDriver;

public class pageloadtimeout {
	public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver ob=new ChromeDriver();
	ob.manage().timeouts().pageLoadTimeout(30, TimeUnit.SECONDS);
	ob.get("https://www.google.com/");
	}
}
