package Practice;

import org.openqa.selenium.chrome.ChromeDriver;

public class P1 {
public static void main(String[] args) throws InterruptedException{
	System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver ob=new ChromeDriver();
		ob.get("https://demo.automationtesting.in/Register.html");
		ob.findElementByXPath("/html/body/section/div/div/div[2]/form/div[1]/div[2]/input").sendKeys("S");
		ob.findElementByXPath("/html/body/section/div/div/div[2]/form/div[1]/div[1]/input").sendKeys("Ranjani");
		ob.findElementByXPath("/html/body/section/div/div/div[2]/form/div[2]/div/textarea").sendKeys("No.14, vpg avenue 3rd street, Mettukuppam, Chennai");
		Thread.sleep(4000);
		}
}