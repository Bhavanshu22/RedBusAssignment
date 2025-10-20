package red.in;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class RedBusAssignment 
{
	@Test
	void test() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		driver.get("https://www.redbus.in/");

		By from = By.xpath("//div[contains(@class,'label___9f9f41')][1]");
		WebElement fromText = wait.until(ExpectedConditions.visibilityOfElementLocated(from));
		fromText.click();


		By searchSuggestionSection = By.xpath("//div[@class=\"searchSuggestionWrapper___a692e8\"]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(searchSuggestionSection));

		selectLocation(driver, wait, "Mumbai"); // From Location

//		Focus on To Section
		selectLocation(driver, wait, "Pune"); // To Location

		By searchButtonLoctor = By.xpath("//button[contains(@class,'searchButtonWrapper')]");
		WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(searchButtonLoctor));
		searchButton.click();

		By primofilterLoctor = By.xpath("//div[contains(text(), 'Primo Bus')]");
		WebElement primofilter = wait.until(ExpectedConditions.elementToBeClickable(primofilterLoctor));
		primofilter.click();

		By sleeperfilerLoctor = By.xpath("//div[contains(text(), 'SLEEPER')]");
		WebElement sleeperfiler = wait.until(ExpectedConditions.elementToBeClickable(sleeperfilerLoctor));
		sleeperfiler.click();

		By countbusLocator = By.xpath("//span[contains(@class, 'subtitle')]");
		WebElement countbus = null;

		if (wait.until(ExpectedConditions.textToBePresentInElementLocated(countbusLocator, "buses"))) 
		{
			countbus = wait.until(ExpectedConditions.visibilityOfElementLocated(countbusLocator));
		}

		System.out.println(countbus.getText());
		
		By tupleWrapperLocator = By.xpath("//li[contains(@class, 'tupleWrapper')]");
		By busNameLocator = By.xpath(".//div[contains(@class, 'travelsName' )]");
	
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		while(true)
		{
			List<WebElement> rowList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tupleWrapperLocator));
			List<WebElement> endofList = driver.findElements(By.xpath("//span[contains(text(),'End of list')]"));
			
			if(!endofList.isEmpty())
			{
				break;
			}
			
			js.executeScript("arguments[0].scrollIntoView({behaviour:'smooth'})", rowList.get(rowList.size()-3));
		}
		
		List<WebElement> rowList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tupleWrapperLocator));
		
		for(WebElement row:rowList)
		{
			String busName = row.findElement(busNameLocator).getText();
			System.out.println(busName);
		}
		
		System.out.println("Total Number of buses loaded with Primo and Sleeper :"+rowList.size());
	}

	
	
	public static void selectLocation(WebDriver driver, WebDriverWait wait, String locationdata) {
		WebElement searchTextBox = driver.switchTo().activeElement(); // Give me that testbox
		searchTextBox.sendKeys(locationdata);

		By searchCategoryLocator = By.xpath("//div[contains(@class,'searchCategory')]");
		List<WebElement> searchList = wait
				.until(ExpectedConditions.numberOfElementsToBeMoreThan(searchCategoryLocator, 1));

		System.out.println(searchList.size());

		WebElement locationsearchResult = searchList.get(0);

		// chaining WebElement
		By locationNamelocator = By.xpath(".//div[contains(@class,'listHeader')]");
		List<WebElement> locatorList = locationsearchResult.findElements(locationNamelocator);

		System.out.println(locatorList.size());

		for (WebElement location : locatorList) {
			String lName = location.getText();

			if (lName.equalsIgnoreCase(locationdata)) {
				location.click();
				break;
			}
		}
		
	}

}
