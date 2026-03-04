package uistore;

import org.openqa.selenium.By;

public class BirthdayGiftPageLocators {

	public static final By firstProductWithShortDelivery=By.xpath("(//div[text()='30-60 mins'])[1]");
	
	public static final By textOfDelivery=By.xpath("//*[@id='productInformation']/div[1]/div[3]/div/div");
}
