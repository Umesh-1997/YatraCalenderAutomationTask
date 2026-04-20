package com.yatra.automation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class YatraAutomationScript {

	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("--start-maximized");
		chromeOptions.addArguments("--disable-notifications"); // Disabling the Pop-up 
		
		WebDriver wd = new ChromeDriver(chromeOptions);
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(10));
		
		wd.get("https://www.yatra.com/");
		
		// Code to handle the Modal/pop-up 
		By closeBtnLocator = By.xpath("(//img[@alt='cross'])[1]");
		WebElement clickBtn = wait.until(ExpectedConditions.elementToBeClickable(closeBtnLocator));
		clickBtn.click();
		
		// clicking on Departure Date(i.e calendar)
		By departureDateButtonLocator = By.xpath("//div[@aria-label=\"Departure Date inputbox\" and @role='button']");
		WebElement departureDateButton = wait.until(ExpectedConditions.elementToBeClickable(departureDateButtonLocator));
		departureDateButton.click();
		
		// Xpath for Selecting current and next month entire calendar

		WebElement currentMonthWebElement = selectTheMonthFromCalendar(wait, 0); // Current Month
		WebElement nextMonthWebElement = selectTheMonthFromCalendar(wait, 1); // Next Month
		
		Thread.sleep(2000);
		
		String lowestPriceForCurrentMonth=getMeLowestPrice(currentMonthWebElement); // Current Month
		String lowestPriceForNextMonth=getMeLowestPrice(nextMonthWebElement); // Next Month
		
		System.out.println(lowestPriceForCurrentMonth);
		System.out.println(lowestPriceForNextMonth);
		
		compareTwoMonthsPrices(lowestPriceForCurrentMonth, lowestPriceForNextMonth);
		
			
			
			
	}

	private static String getMeLowestPrice(WebElement monthWebElement) {
		
		By priceLocator = By.xpath(".//span[contains(@class,\"custom-day-content\")]");
		List<WebElement> currentMonthPriceList = monthWebElement.findElements(priceLocator);
		int lowestPrice=Integer.MAX_VALUE;
		WebElement priceElemet=null;
		for(WebElement currentMonthPrice : currentMonthPriceList)
		{
			String priceList=currentMonthPrice.getText();
			if(priceList.length()>0) {
			priceList=priceList.replace("₹","").replace(",","");
			// First we will convert String into int using Wrapper Class
			int priceInt = Integer.parseInt(priceList);
			if(priceInt<lowestPrice)
			{
				lowestPrice= priceInt;
				priceElemet=currentMonthPrice;
				
			}
		}
		}
		
		WebElement currentMonthDateElement=priceElemet.findElement(By.xpath(".//../.."));
		System.out.println("==============="+currentMonthDateElement.getText()+"===========");
		String result = currentMonthDateElement.getAttribute("aria-label")+"---- Price is Rs"+lowestPrice;
		return result;
	}
	
	public static WebElement selectTheMonthFromCalendar(WebDriverWait wait,int index) {
		By calendarMonthsLocator = By.xpath("//div[@class=\"react-datepicker__month-container\"]");
		List<WebElement> calenderMonthsList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(calendarMonthsLocator));
		System.out.println(calenderMonthsList.size());
		
		// Selecting current calender Month
		WebElement monthCalendarWebElement = calenderMonthsList.get(index); // Get Current Month
		return monthCalendarWebElement;
	}
	
	public static void compareTwoMonthsPrices(String currentMonthPrice,String nextMonthPrice)
	{
		int currentMonthRSIndex = currentMonthPrice.indexOf("Rs");
		int nextMonthRSIndex = nextMonthPrice.indexOf("Rs");
		
		String currentPrice = currentMonthPrice.substring(currentMonthRSIndex+2);
		String nextPrice = nextMonthPrice.substring(nextMonthRSIndex+2);
		
		int current = Integer.parseInt(currentPrice);
		int next = Integer.parseInt(nextPrice);
		
		if(current<next) {
			System.out.println("The Lowest Price for 2 Months is "+current);
		}else if(current == next) {
			System.out.println("Both Month have same Lowest Price !! Select as per your wish");
		}else {
			System.out.println("The Lowest Price for 2 Months is "+next);
		}
		 
	}
}
