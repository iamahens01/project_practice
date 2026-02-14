package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.Base;

public class PriceFilterPage extends Base {
	
	public PriceFilterPage(WebDriver driver){
		this.driver=driver;
	}
	
	By checkBox= By.xpath("//input[@type='checkbox']");
	By priceSelect=By.xpath("(//select)[1])");
	By priceList=By.xpath("//p[contains(text(),'₹' )]");
	
	public WebElement getCheckBox() {
		return this.driver.findElement(checkBox);
	}


	public WebElement getpriceSelect() {
		return this.driver.findElement(priceSelect);
	}

	public List<WebElement> getpriceList() {
		return this.driver.findElements(priceList);
	}

}
