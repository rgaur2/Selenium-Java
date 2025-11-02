package com.designacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.designacademy.AbstractComponents.AbstractComponent;

public class Productcatalogue extends AbstractComponent {
 
	
	WebDriver driver;
	
	public Productcatalogue(WebDriver driver)
	{     super(driver);
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	//WebElement userEmail = driver.findElement(By.id("userEmail"));
	
	@FindBy(id=".mb-3")
	List<WebElement> products;
	

	@FindBy(css=".ng-animating")
	WebElement  spinner;
	
	
	By productsBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By  toastMessage = By.cssSelector("#toast-container");
	
	    
	

	public List<WebElement>  getProductList()
	{
		waitForWebElementToAppear(productsBy);
		
		return products;
	}
	
	
	public WebElement getProductByName(String productName)
	{
		WebElement prod = getProductList().stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		
		return prod;
	}
	
	
	public void addProductToCart( String productName) throws InterruptedException{
		WebElement prod = getProductByName(productName);
		prod.findElement(addToCart).click();
		waitForWebElementToAppear(toastMessage);
		waitElementToDisAppear(spinner);
		
	}

	

	
	
	
}
