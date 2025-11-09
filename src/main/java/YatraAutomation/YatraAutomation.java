package YatraAutomation;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class YatraAutomation {
	
	public static void main(String args[]) throws  InterruptedException
	{
		
		ChromeOptions chromeoptions= new ChromeOptions();
		chromeoptions.addArguments("--disable-notifications");
		chromeoptions.addArguments("--incognito");
		chromeoptions.setPageLoadStrategy(PageLoadStrategy.EAGER);

		WebDriver driver= new ChromeDriver(chromeoptions);

		driver.get("https://www.yatra.com/");
		
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(60));
		
		
	By popupLocator=By.xpath("//div[contains(@class,\"style_popup\")][1]");
	try
	{
	WebElement popupElement=wait.until(ExpectedConditions.visibilityOfElementLocated(popupLocator));
	WebElement crossButton=popupElement.findElement(By.xpath("//img[@alt=\"cross\"]"));
	crossButton.click();
	System.out.println("I am here in first time click popup");
	}
	catch(Exception e)
	{
		System.out.println("Pop up not shown1");
	}
		
		By departureDateLocator = By.xpath("//div[@aria-label=\"Departure Date inputbox\" and @role=\"button\"]");
		WebElement departuredateelement=wait.until(ExpectedConditions.elementToBeClickable(departureDateLocator));
		departuredateelement.click();
		System.out.println("I am here first time click departuredate");

		/*((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", departuredateelement);
		Thread.sleep(1000); // wait a bit
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", departuredateelement);

		System.out.println("Clicked departure date successfully!");
		
		By popupLocator1=By.xpath("//div[contains(@class,\"style_popup\")][1]");
		try
		{
		WebElement popupElement=wait.until(ExpectedConditions.visibilityOfElementLocated(popupLocator1));
		WebElement crossButton=popupElement.findElement(By.xpath("//img[@alt=\"cross\"]"));
		crossButton.click();
		System.out.println("I am here in second time click popup");
		}
		catch(Exception e)
		{
			System.out.println("Pop up not shown2");
		}*/

	
	WebElement juneMonthCalender=selectTheMonthFromCalender(wait,0);
	System.out.println("juneMonthCalender value is"+juneMonthCalender.getText());
	WebElement julyMonthCalender=selectTheMonthFromCalender(wait,1);
	System.out.println("julyMonthCalender value is"+julyMonthCalender.getText());
	String junelowestPrice= getLowPrice(juneMonthCalender);
	System.out.println("junelowestPrice is"+junelowestPrice);
	
	String julylowestPrice= getLowPrice(julyMonthCalender);
	System.out.println("julylowestPrice is"+julylowestPrice);
	
	compareMonthPrices(junelowestPrice,julylowestPrice);
	
	}
	public static String getLowPrice(WebElement monthWebElement)
	{
		System.out.println("Inside getlowestprice method initial"+monthWebElement);
		By priceLocator= By.xpath(".//span[contains(@class,\"custom-day-content\")]");
		
		List<WebElement> junepriceList=monthWebElement.findElements(priceLocator);
		int lowestNo= Integer.MAX_VALUE;
		WebElement priceElement=null;
		for (WebElement selectedprice : junepriceList)
		{
			System.out.println("dates are"+selectedprice.getText());
			String pricestring = selectedprice.getText(); 
			if(pricestring.length() >0)
			{
				
			pricestring =pricestring.replace("₹","").replace(",","");
			int intPrice= Integer.parseInt(pricestring);
			if(intPrice< lowestNo)
			{
				lowestNo=intPrice;
				priceElement=selectedprice;

			}}
			System.out.println("The lowest no is "+lowestNo);
		}
		
		WebElement dateElement= priceElement.findElement(By.xpath(".//../.."));
		System.out.println(dateElement.getAttribute("aria-label"));
		String result=dateElement.getAttribute("aria-label") +"price is Rs"+ lowestNo;
		System.out.println("Inside getLowPrice Method result value is"+result);
		return result;
		}
	
		
	
	
	public static WebElement selectTheMonthFromCalender(WebDriverWait wait,int index)

	{
	By calenderMonthContainer =  By.xpath("//div[@class=\"react-datepicker__month-container\"]");
		//driver.findElements(calenderMonthContainer);
	List<WebElement> listofcalenderelements=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(calenderMonthContainer));
	System.out.println("the size"+listofcalenderelements.size());
	WebElement monthcalenderElement=listofcalenderelements.get(index);
	System.out.println("here selecting month "+monthcalenderElement.getText());
	return monthcalenderElement;
		
	}
	
	public static void compareMonthPrices(String junelowestPrice,String julylowestPrice)
	{
		//System.out.println("Inside compare"+junelowestPrice+julylowestPrice);
		int indexofjuneRS=junelowestPrice.indexOf("Rs");
		int indexofjulyRS=julylowestPrice.indexOf("Rs");
		String junerealPrice=junelowestPrice.substring(indexofjuneRS+2);
		String julyrealPrice=julylowestPrice.substring(indexofjulyRS+2);
		int junerealPriceint= Integer.parseInt(junerealPrice);
		int julyrealPriceint=Integer.parseInt(julyrealPrice);
		System.out.println(junerealPriceint);
		System.out.println(julyrealPriceint);
		if(junerealPriceint< julyrealPriceint)
		{
			System.out.println("The lowest price is"+junerealPriceint);
		}
		else if(junerealPriceint==julyrealPriceint)
		{
			System.out.println("The prices are same choose what ever u want");
			
		}
		else
			System.out.println("The lowest price is"+julyrealPriceint);
	}
	
	
	}
	



