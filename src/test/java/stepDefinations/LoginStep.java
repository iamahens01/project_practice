package stepDefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;


import base.*;

import pageObjects.PriceFilterPage;


public class LoginStep extends Base {
	
	Select select;
	String rangeValue;
	 PriceFilterPage priceFilterPage;
	 private static final Logger Logger=LogManager.getLogger(LoginStep.class);
	@Given("User is on search screen")
	public void user_is_on_search_screen() {
		
		try {
			Logger.debug("code has reached given method");
			driver.get(this.getUrl());
			Logger.debug("URL is launched");

			driver.manage().window().maximize();
			Logger.debug("Maximized Happened");
			Thread.sleep(7000);
//			driver.findElement(By.xpath("//input[@type='checkbox']")).click();
			this.priceFilterPage=new PriceFilterPage(driver);
			
			this.priceFilterPage.getCheckBox().click();
			Logger.debug("checkbox got clicked");
		}
		
		catch(Exception ex) {
			Logger.fatal("Exception in given:"+ex.getMessage());

		}
	 
 
	}


@When("dropdown filter by price is clicked") 
	public void dropdown_filter_by_price_is_clicked()throws InterruptedException {
	
	try {
		Thread.sleep(3000);
		select =new Select(driver.findElement(By.xpath("(//select)[1]")));
		Logger.debug("price filter is selected");
		Thread.sleep(3000);
		
	}
	catch(Exception ex) {
		
		Logger.fatal("Exception in when1:"+ex.getMessage());
	}

	

	   
}
	@When("Range {string} is selected")
	public void range_is_selected(String range)  {
		
		try {
			rangeValue=range;
			select.selectByVisibleText(rangeValue);
			Logger.debug("Dropdown is selected"+range);
			Thread.sleep(3000);
			
		}
		
		catch(Exception ex) {
			Logger.fatal("Exception in when2:"+ex.getMessage());
			
		}
		
	}
	
	@Then("price is validated")
	public void price_is_validated()  {
		
		
		try {
			Thread.sleep(3000);
			OptionalInt result=OptionalInt.empty();
			List<WebElement>priceList= driver.findElements(By.xpath("//p[contains(text(),'₹' )]"));
		    if(rangeValue.contains("Below")) {
		    	rangeValue=rangeValue.replaceAll("[^0-9]","");
		    	result=priceList.stream().limit(3).map(s->s.getText()).map(s->s.replaceAll("[^0-9]", "")).mapToInt(Integer::parseInt).filter(s->s>Integer.parseInt(rangeValue)).findAny();
	            Logger.debug("Below Ended");
		    }
		    else if(rangeValue.contains("-")) {
		    	
		    	Logger.debug("BETWEEN STARTED");
		    	rangeValue=rangeValue.replaceAll("[^0-9-]","");
		    	String minValue=rangeValue.split("-")[0];
		    	String maxValue=rangeValue.split("-")[1];
		    	result=priceList.stream().map(s->s.getText()).map(s->s.replaceAll("[^0-9]", "")).mapToInt(Integer::parseInt).filter(s->s>Integer.parseInt(maxValue)||s<Integer.parseInt(minValue)).findAny();
		    	
		    	Logger.debug("BETWEEN ENDED");
		    }
		    
		    else if(rangeValue.contains("Above")){
		    	rangeValue=rangeValue.replaceAll("[^0-9]","");
		    	Logger.debug("ABOVE Started");  
		    	result=priceList.stream().map(s->s.getText()).map(s->s.replaceAll("[^0-9]", "")).mapToInt(Integer::parseInt).filter(s->s<Integer.parseInt(rangeValue)).findAny();
		    	Logger.debug("ABOVE ENDED");

		    	
		    }
		    
		    if(result.isPresent()) {
		    	Assert.assertTrue(false);
		    }
		}
		
		catch(Exception ex) {
			Logger.fatal("Exception in when2:"+ex.getMessage());
		}
			
		}
		
		
	
}
