package uistore;

import org.openqa.selenium.By;

public class HomePageLocators {


    public static final By noThanks=By.xpath("//button[text()='No, Thanks']");
    
    public static final By whereToDeliver=By.xpath("//span[text()='Where to deliver?']");

    public static final By pincode=By.id("pincode-location-input");

    public static final By location=By.xpath("//ul[@id='pincode-list-dropdown']/li");

    public static final By continueShopping=By.xpath("(//button)[3]");
	
	public static final By flowers=By.cssSelector("a[aria-label='Flowers']");
	
	public static final By exoticFlowers=By.xpath("(//div[text()='Exotic Flowers'])[2]");
	
	public static final By corporate=By.id("corporate");
	
	public static final By quirkyCelebrations=By.xpath("//p[text()='Quirky Celebrations']");
	
	public static final By hatkeGifts=By.xpath("(//div[text()='Hatke Gifts'])[5]");
	
	public static final By pickFlowers=By.xpath("//p[text()='Pick Their Fav Flowers']");
	
	public static final By orchids=By.xpath("(//div[text()='Orchids'])[2]");
	
	public static final By homeAndLivingGifts=By.xpath("//p[text()='Home & Living Gifts']");
	
	public static final By homeDecor=By.xpath("//div[text()='home decor']");
	
//	public static final By birthdayGift=By.xpath("(//div[text()='Birthday Gifts'])[2]");
	
	public static final By birthdayGift=By.xpath("//div[text()='Birthday Gifts']");
	
	public static final By sendGiftsAbroad=By.xpath("//p[text()='Send Gifts Abroad']");
	
	public static final By australia=By.xpath("//div[text()='Australia']");
	
	public static final By kitchenAndDining=By.xpath("//div[text()='kitchen & dining']");
	
	public static final By anniversary=By.cssSelector("a[aria-label='Anniversary']");
	
	public static final By chocolates=By.xpath("(//*[@id='Chocolates']/div/div)[3]");
	
	public static final By mixedFlowers=By.xpath("//div[text()='Mixed Flowers']");
	
	public static final By red=By.xpath("//div[text()='Red']");
	
	public static final By carnations=By.xpath("(//div[text()='Carnations'])[2]");
	
	public static final By searchBar=By.xpath("(//input[@id='search_bar'])[1]");
	
	public static final By roses=By.xpath("(//div[text()='Roses'])[2]");
	
	public static final By flowerBestSeller=By.xpath("//div[text()='Flower Bestsellers']");
	
	public static final By sunFlowers=By.xpath("//div[text()='Sunflowers']");
	
	public static final By her=By.xpath("//div[text()='Her']");
	
	public static final By bride=By.xpath("//div[text()='Bride']");
	
	public static final By gerberas=By.xpath("(//div[text()='Gerberas'])[2]");
	
	public static final By singapore=By.xpath("//div[text()='Singapore']");
	
	public static final By pincodeDiv=By.xpath("//*[@id='location-and-country-popup']/div[1]/div");
	
	public static final By dropDownDiv=By.xpath("//ul[@id='pincode-list-dropdown']");
	
}
