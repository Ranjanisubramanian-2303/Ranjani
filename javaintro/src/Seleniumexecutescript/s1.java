package Seleniumexecutescript;

import org.openqa.selenium.chrome.ChromeDriver;

public class s1 {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver ob=new ChromeDriver();
	ob.get("https://www.google.com");
	System.out.println(ob.executeScript("return document.title")); //to print the site title 
	System.out.println(ob.executeScript("return document.URL")); //to print the url
	ob.quit();
}
}
