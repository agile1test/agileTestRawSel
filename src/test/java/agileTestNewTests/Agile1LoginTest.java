package agileTestNewTests;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import baseClasses.BaseTest;
import pageObject.LoginPageObjects;
import pageObject.NavPageObjects;

public class Agile1LoginTest extends BaseTest {
	
//	1. open browser & Navigate to "https://agile1test.com/"
//	2. Click on Sign In Link
//	3. Insert Valid Email
//	4. Insert Valid Password
//	5. Click on Login button
//positive
	

	public static void main(String[] args) {
		
		testSetup("chrome");
		nav.clickSignIn();
		login.insertEmail("a@a.com");
		login.insertPassword("asdasdsa");
		login.clickLogin();
		assertText(login.getPassAlertText(), "Incorrssword.");
		testTeardown();

	}
	//negativ
	

}
