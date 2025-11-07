package com.rci.abm.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	
	@FindBy(name = "email")
	WebElement emailId;
	
	@FindBy(name = "password")
	WebElement pwd;
	
	@FindBy(xpath = "//*[@id=\"form\"]/div/div/div[1]/div/form/button")
	WebElement btnLogin;
	
	@FindBy(xpath = "//*[@id=\"form\"]/div/div/div[1]/div/form/p")
	WebElement errorMessage;
	
	@FindBy(xpath = "//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[10]")
	WebElement loggedInUser;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
		
	public void enterEmail(String email) {
		emailId.clear();
		emailId.sendKeys(email);
	}
	
	public void enterPassword(String password) {
		pwd.clear();
		pwd.sendKeys(password);
	}
	
	public void clickLogin() {
		btnLogin.click();
	}
	
	public void login(String un, String pass) {
		emailId.clear();
		emailId.sendKeys(un);
		pwd.clear();
		pwd.sendKeys(pass);
		btnLogin.click();
	}
	
	public String getErrorMessage() {
		return errorMessage.getText();
	}
	
	public String getLoggedInUser() {
		return loggedInUser.getText();
	}
	
	public String getCurrentUrl() {
		return driver.getCurrentUrl();
	}
}
