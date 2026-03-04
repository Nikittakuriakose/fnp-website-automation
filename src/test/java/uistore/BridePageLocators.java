package uistore;

import org.openqa.selenium.By;

public class BridePageLocators {

	public static final By firstProduct=By.xpath("//*[@id='plpProduct']/div[1]/div/a");
	
	public static final By buyNow=By.cssSelector("button[title='Buy Now']");
	
	public static final By warning=By.xpath("//p[text()='Please Select Delivery Date']");
}
