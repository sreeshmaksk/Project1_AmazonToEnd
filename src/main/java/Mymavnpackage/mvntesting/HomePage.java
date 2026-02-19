package Mymavnpackage.mvntesting;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage 
{
       WebDriver driver;
       WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
       FluentWait<WebDriver> fwait=new   FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10)).pollingEvery(Duration.ofSeconds(1)).ignoring(NoSuchElementException.class).ignoring(NullPointerException.class);
       
       
	@FindBy(xpath="//div[@id='nav-link-accountList']")
	private WebElement accountAndList;
	
	@FindBy(linkText="Sign in")
	private WebElement signin;
	
	@FindBy(xpath="//span[text()='Sign Out']")
	private WebElement signout;
	
	@FindBy(id="twotabsearchtextbox")
	private WebElement searchtextbox;
	
	public void hoverOverOnAccountAndList(WebDriver driver)
	{
		fwait.until(ExpectedConditions.visibilityOf(accountAndList));
		Actions a1=new Actions(driver);
		a1.moveToElement(accountAndList).perform();
	}
	public void clickSiginin()
	{
		wait.until(ExpectedConditions.elementToBeClickable(signin));
		signin.click();
	}
	public void searchingProduct()
	{
		wait.until(ExpectedConditions.visibilityOf(searchtextbox));
		searchtextbox.sendKeys("shoe"+Keys.ENTER);	
		}
	public void clickSignout()
	{
		wait.until(ExpectedConditions.elementToBeClickable(signin));
		signout.click();
	}
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
}
