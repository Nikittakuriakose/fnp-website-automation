package uistore;

import org.openqa.selenium.By;

public class FirstExoticFlowerPageLocators {

	public static final By tommorow=By.id("Tomorrow");
	
	public static final By expressDelivery=By.xpath("//p[text()='Express Delivery']");
	
	public static final By timeSlot=By.xpath("//*[@id='time-slot-selection-section']/div/div[2]/div/div/div[1]/div/div/span");
	
	public static final By addToCart=By.cssSelector("button[title='Add To Cart']");
	
	public static final By continueButton=By.xpath("//div[contains(text(),'Continue')]");
	
	public static final By cart=By.xpath("//span[text()='Cart']");
}
