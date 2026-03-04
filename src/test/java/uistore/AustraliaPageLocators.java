package uistore;

import org.openqa.selenium.By;

public class AustraliaPageLocators {

//	public static final By welcomeText=By.xpath("(//h2)[1]/div");
	
	public static final By welcomeText=By.xpath("(//*[@id='microSiteContent']/div[1]/h2/text())[2]");
	
	public static final By occasions=By.xpath("//*[@id='quick-search-form']/div[1]");
	
	public static final By wedding=By.xpath("(//div[text()='Wedding'])[2]");
	
	public static final By findButton=By.id("quick-search-btn");
	
	public static final By weddingGiftHeading=By.xpath("//*[@id='mainContent']/div[1]/div/div/div[2]/div/div[1]/div[1]/h1");
	
	public static final By whereToDeliver=By.xpath("//span[text()='Where to deliver?']");

    public static final By city=By.id("city-suggestion-input");

    public static final By location=By.xpath("(//ul[@id='city-list-item']/li)[1]");

    public static final By continueShopping=By.xpath("(//button)[3]");
}