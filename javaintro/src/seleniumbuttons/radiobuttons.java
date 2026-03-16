package seleniumbuttons;

import org.openqa.selenium.chrome.ChromeDriver;

public class radiobuttons {
public static void main(String[] args) throws InterruptedException 
{
	System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver ob=new ChromeDriver();
	ob.get("https://www.letskodeit.com/practice");
	//ob.findElementById("bmwradio").click();
	//Thread.sleep(300);
	//ob.findElementById("benzradio").click();
	//Thread.sleep(300);

	
	ob.findElementById("bmwcheck").click();
	Thread.sleep(4000);
	ob.findElementById("benzcheck").click();
	Thread.sleep(4000);
	ob.findElementById("hondacheck").click();
	Thread.sleep(4000);
	
	}


}
