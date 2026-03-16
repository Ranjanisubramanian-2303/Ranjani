package Dynamicxpath;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class C1 {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob=new ChromeDriver();
		ob.get("http://www.mycontactform.com");
		
		//Dynamic xpath => Following and preceding
		
		//Following Syntax: sourceelementxpath//following::target elementstagname
		//username --> login
		
		//ob.findElementByXPath("//*[@id=\"user\"]//following::input[2]").click();
		
		//Preceding
		//ob.findElementByXPath("//*[@id=\"right_col_top\"]/form/div/input//preceding::input[2]").sendKeys("Ranjani");
		
		//parent -> child Dynamic Path
		//Syntax -> parentxpath//child::child tagname
		//String s = ob.findElementByXPath("//*[@id=\"right_col_bottom\"]//child::p[4]").getText();
		//System.out.println(s);
		
		//child-> parent Dynamic Path
		//Syntax -> childxpath//parent::parent tagname
		//Dimension s = ob.findElementByXPath("//*[@id=\"right_col_bottom\"]/p[2]//parent::div").getSize();
		//System.out.println(s);
		
		//Following-sibling Dynamic Path
		//String s = ob.findElementByXPath("//*[@id=\"right_col_bottom\"]/img//following-sibling::p[3]").getText();
	    //System.out.println(s);
		
		//Preceding-sibling Dynamic Path
		String s = ob.findElementByXPath("//*[@id=\"right_col_bottom\"]/p[3]//preceding-sibling::p[1]").getText();
		System.out.println(s);
	}
}
