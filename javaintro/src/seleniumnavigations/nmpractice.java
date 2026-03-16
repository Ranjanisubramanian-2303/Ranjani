package seleniumnavigations;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class nmpractice {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\ranja\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob =new ChromeDriver();
	    ob.get("https://www.facebook.com/");
	    
	    ob.manage().window().maximize();
	    
	  ob.executeScript("window.open('https://www.google.com/','_blank');");
	 

	//get the control of first tab: driver.getwindowhandle()=> String => parent
	 //get the control of both tabs: driver.getwindowhandles() s1={google, mycontactform.com}

	String parent=ob.getWindowHandle();// control will be in the parent window //google
	 // collecting all the handle
	  Set<String> s1 = ob.getWindowHandles();// 2(both the tabs = collected)
	  
	  //step3: iteration
	 
	  
	// iterate through the elements present in set
	  Iterator<String> I1 = s1.iterator();  // hasNext , next()
	while(I1.hasNext())// whether any content is there 
	    {
	      String child_window=I1.next();
	      if(!parent.equals(child_window))
	    	  { // control is moved to child window 
	        ob.switchTo().window(child_window);
	        System.out.println(ob.getTitle());
	        Thread.sleep(4000);
	        ob.findElementByLinkText("Privacy").click();
	        Thread.sleep(4000);
	        ob.close();
	      } 
	    }
	  
	 /*parent: google
	  *s={google.com, mycontactform.com}
	  *
	  *first iteration: I1 points to first element, google
	  *I1.hasnext=> content is there
	  *     I1.next reads google.com and store in child_window; child_window=google
	  *     if parent!=child_window ;    google!=google
	  *     
	  *second iteration: I1 points to second element , mycontactform.com
	  *I1.hasnext-> content is tere
	  *      I1. next reads mycontactform.com and stored in child_window    child_window=mycontactform.com
	  *      parent!=child_window
	  *      google!=mycontactform.com
	  *           switching control to child_window
	  *           moving cursor to mycontactform.com
	  *           title
	  *           4 seconds
	  *           Help
	  *           4 seconds
	  *           close ; closes the tab which is in focus
	  *           
	  third iteration: no content in set; loop terminate
	  * 
	   */

	  ob.switchTo().window(parent);//google 
	  System.out.println(ob.getTitle());// google
	  
	  Thread.sleep(5000);
	  Set<Cookie> s = ob.manage().getCookies();
	  System.out.println("Number of cookies "+s.size());
	  Thread.sleep(5000);
	  ob.quit();
}
}
