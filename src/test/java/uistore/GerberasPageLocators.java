package uistore;

import org.openqa.selenium.By;

public class GerberasPageLocators {
	
	public static final By arrangeMent=By.xpath("//span[text()='Arrangement']");

//	public static final By firstArrangement=By.xpath("//input[@id='checkbox-Arrangement_0']");
	
	public static final By firstArrangement=By.xpath("//*[@id='mainContent']/div[1]/div/div/div[2]/div[1]/div/div[2]/div[8]/div[1]/div/label/span");
	
	public static final By color=By.xpath("//span[text()='Color']");
	
//	public static final By pinkColor=By.id("checkbox-Color_1");
	
	public static final By pinkColor=By.xpath("//span[contains(text(),'Pink')]");
}
