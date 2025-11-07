package com.rci.abm.tests;

import java.io.IOException;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.rci.abm.base.BaseTest;
import com.rci.abm.pages.LoginPage;
import com.rci.abm.utils.ExcelUtils;

public class LoginTest extends BaseTest {

	LoginPage loginPage;
	ExcelUtils excelUtils;

	@BeforeTest
	public void setup() throws IOException {
		excelUtils = new ExcelUtils("testData/LoginData.xlsx", "Sheet1");
	}

	@Test (description = "Login Faild Test Case")
	public void TC_001(){
		String un = excelUtils.getCellData(1, 0);
		String pwd = excelUtils.getCellData(1, 1);
		loginPage = new LoginPage(driver);
		driver.get("https://automationexercise.com/login");
		loginPage.login(un, pwd);
		String errorMag = loginPage.getErrorMessage();
		System.out.println("Login faild due to " + errorMag);
	}
	
	@Test (description = "Login Success Test Case")
	public void TC_002(){
		String un = excelUtils.getCellData(2, 0);
		String pwd = excelUtils.getCellData(2, 1);
		loginPage = new LoginPage(driver);
		driver.get("https://automationexercise.com/login");
		loginPage.login(un, pwd);
		String user = loginPage.getLoggedInUser().trim();
		System.out.println("Login success : " + user);
	}
}
