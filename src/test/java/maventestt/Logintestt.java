package maventestt;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Logintestt {
	  WebDriver driver;

	    @BeforeMethod
	    public void setup() {
	        WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	    }

	    @Test
	    public void testLoginPageTitle() {
	        driver.get("https://www.saucedemo.com/");
	        String actualTitle = driver.getTitle();
	        System.out.println("Page title: " + actualTitle);
	        Assert.assertEquals(actualTitle, "Swag Labs", "Title mismatch!");
	    }

	    @Test
	    public void testInvalidLogin() {
	        driver.get("https://www.saucedemo.com/");
	        WebElement username = driver.findElement(By.id("user-name"));
	        WebElement password = driver.findElement(By.id("password"));
	        WebElement loginBtn = driver.findElement(By.id("login-button"));

	        username.sendKeys("invalid_user");
	        password.sendKeys("wrong_pass");
	        loginBtn.click();

	        String errorMsg = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
	        Assert.assertTrue(errorMsg.contains("Epic sadface"), "Error message not displayed!");
	    }

	    @AfterMethod
	    public void tearDown() {
	        driver.quit();
	    }
}
