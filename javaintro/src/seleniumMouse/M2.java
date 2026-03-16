package seleniumMouse;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class M2 {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver ob=new ChromeDriver();
	ob.get("https://jqueryui.com/droppable/");
	
	//Drag and drop 
	//webelements: present inside the frame
	//switch ur control to that frame
	//id, name or index
	ob.switchTo().frame(0);
	Actions ac = new Actions(ob);
	WebElement e1 = ob.findElementById("draggable");
	WebElement e2 = ob.findElementById("droppable");
	Thread.sleep(4000);
	}
}
