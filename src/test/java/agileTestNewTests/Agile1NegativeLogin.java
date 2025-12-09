package agileTestNewTests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import baseClasses.BaseTest;
import pageObject.LoginPageObjects;
import pageObject.NavPageObjects;

public class Agile1NegativeLogin extends BaseTest{
public static void main(String[] args) {
	testSetup("Chrome");
	nav.clickSignIn();
	login.insertEmail("b@b.com");
}
}
