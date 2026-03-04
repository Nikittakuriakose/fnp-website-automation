package uistore;

import org.openqa.selenium.By;

public class ChocolatePageLocators {

	public static final By firstChocolate=By.xpath("//*[@id='plpProduct']/div[1]/div/a");
	
	public static final By description=By.xpath("//*[@id='productDescriptionBox']/div[1]/div[1]/button");
	
	public static final By descriptionText=By.xpath("//*[@id='productDescriptionBox']/div[2]/div/div/div/p/b");
		
	public static final By instructions=By.xpath("//*[@id='productDescriptionBox']/div[1]/div[2]/button");
	
	public static final By instructionsText=By.xpath("//*[@id='productDescriptionBox']/div[2]/div/div/div/ul[1]/li[1]");
	
	public static final By deliveryInfo=By.xpath("//*[@id='productDescriptionBox']/div[1]/div[3]/button");
	
	public static final By deliveryInfoText=By.xpath("//*[@id='productDescriptionBox']/div[2]/div/div/div/ul/li[1]");
	
}
