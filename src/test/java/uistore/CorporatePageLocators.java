package uistore;

import org.openqa.selenium.By;

public class CorporatePageLocators {

	public static final By enquire=By.cssSelector("img[alt='custom corporate gifts']");
	
	public static final By name=By.xpath("(//input[@placeholder='Contact Person'])[1]");
	
	public static final By phoneNumber=By.xpath("(//input[@placeholder='Contact Number'])[1]");
	
	public static final By email=By.xpath("(//input[@placeholder='Contact Email'])[1]");
	
	public static final By quantity=By.xpath("(//input[@placeholder='Quantity'])[1]");
	
	public static final By company=By.xpath("(//input[@placeholder='Company Name'])[2]");
	
	public static final By submit=By.xpath("(//input[@value='Submit'])[2]");
	
	public static final By heading=By.tagName("h1");
	
	public static final By aboutUs=By.xpath("//*[@id='offcanvasNavbar2']/div/ul/li[6]/a");
	
	public static final By visionAndMission=By.xpath("//a[text()='Vision & Mission']");
	
	public static final By warning=By.xpath("//div[text()='Name cannot be empty.']");
}
