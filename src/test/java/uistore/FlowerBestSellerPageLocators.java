package uistore;

import org.openqa.selenium.By;

public class FlowerBestSellerPageLocators {

	public static final By plusButton=By.xpath("//*[@id='mainContent']/div[1]/div/div/div[2]/div[1]/div/div[2]/div[3]/button/img");
	
	public static final By firstOption=By.xpath("//input[@id='checkbox-FTGFTYPE_Flowers_0']");
	
	public static final By clearAll=By.xpath("//h6[text()='Clear All']");
	
	public static final By firstProduct=By.xpath("//*[@id='plpProduct']/div[1]/div/a");
	
	public static final By offersAvailable=By.xpath("//p[text()='Offers Available']");
	
	public static final By listOfOffers=By.xpath("//*[@id='offers-module-wrapper']/div/div");
	
	public static final By image=By.id("original-image-wrapper");
	
	public static final By closeButton=By.xpath("//*[@id='popOver']/div/div/div/div[1]/div/button/div[2]/img");
}
