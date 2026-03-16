package seleniumlocators;

import org.openqa.selenium.chrome.ChromeDriver;

public class css {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver ob=new ChromeDriver();
	ob.get("https://www.mycontactform.com/");
	/// 7 manual ways and shortcut
	//1. tagname and id combination --> syntax: tagname#id
	//ob.findElementByCssSelector("input#user").sendKeys("hi");
	
	//2. tagname and classname --> syntax: tagname.classname
	//ob.findElementByCssSelector("input.txt_log").sendKeys("hello");
	
	//3. tagname and attribute --> syntax: tagname[attribute = 'value']
	//ob.findElementByCssSelector("input[type='text']").sendKeys("hi");
	
	//4. Tagname, class and attribute --> syntax: tagname.classname[attribute = 'value']
	//ob.findElementByCssSelector("input.txt_log[type='text']").sendKeys("hi");
	
	//5. Tagname and prefix of attribute --> syntax: tagname[attribute^ = 'prefix value']
	//ob.findElementByCssSelector("input[type^='te']").sendKeys("hi");
	
	//6. Tagname and Suffix of attribute --> syntax: tagname[attribute$ = 'suffix value']
	//ob.findElementByCssSelector("input[type$='xt']").sendKeys("hi");
	
	//7. Tagname and substring of attribute --> syntax: tagname[attribute* = 'substring value']
	//ob.findElementByCssSelector("input[type*='ex']").sendKeys("hi");
	
	
	ob.findElementByCssSelector("#user").sendKeys("hello");// Shortcut for CSS selector code
}
}
