package seleniumlocators;

import org.openqa.selenium.chrome.ChromeDriver;

public class xpath {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob=new ChromeDriver();
		ob.get("https://www.mycontactform.com/");
		
		//xpath -> Types -> relative xpath and absolute xpath
		// Absolute xpath -> Starts with / and find the element from the root
		
		//Shortcut -> copy -> copy Full xpath
		      //ob.findElementByXPath("//*[@id=\"pass\"]").sendKeys("hi");
		
		
		//relative xpath -> starts with //
		//Shortcut -> copy -> copy xpath
		       //ob.findElementByXPath("//*[@id=\"user\"]").sendKeys("Ranjani");
		//Syntax for relative xpath -> //*[@locator/attribute='value']
		//locator
		      //ob.findElementByXPath("//*[@class='txt_log']").sendKeys("hi");
		//attribute
		ob.findElementByXPath("//*[@type='text']").sendKeys("Jolly");
	}

}
