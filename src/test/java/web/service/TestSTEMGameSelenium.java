package web.service;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

import io.github.bonigarcia.wdm.WebDriverManager;
import web.MyServer;

public class TestSTEMGameSelenium {

	private static WebDriver driver;
	private static ConfigurableApplicationContext server;

	private static final String BASE_URL = "http://127.0.0.1:8080";

	@BeforeClass
	public static void setUp() throws Exception {
		// Start the Spring Boot web server automatically.
		server = SpringApplication.run(MyServer.class);

		// Wait for the server to start properly.
		Thread.sleep(8000);

		// Open Chrome browser automatically.
		WebDriverManager.chromedriver().setup();

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");

		driver = new ChromeDriver(options);
	}

	@AfterClass
	public static void tearDown() {
		// Close Chrome after testing.
		if (driver != null) {
			driver.quit();
		}

		// Stop the web server after testing.
		if (server != null) {
			server.close();
		}
	}

	@Test
	public void testCompleteSTEMGameWithCorrectAnswers() throws Exception {

		// Step 1: Open login page.
		driver.get(BASE_URL + "/login");

		// Step 2: Enter correct login details.
		driver.findElement(By.id("username")).sendKeys("palak");
		driver.findElement(By.id("passwd")).sendKeys("palak_pass");
		driver.findElement(By.id("dob")).sendKeys("2000-01-01");

		// Step 3: Click Login button.
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		// Step 4: Check Q1 page is opened.
		Thread.sleep(1000);
		Assert.assertTrue(driver.getCurrentUrl().contains("/q1"));
		System.out.println("Login test is correct. Q1 page opened.");

		// Step 5: Perform Q1 addition automatically.
		driver.findElement(By.id("number1")).sendKeys("2");
		driver.findElement(By.id("number2")).sendKeys("3");
		driver.findElement(By.id("result")).sendKeys("5");
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		// Step 6: Check Q2 page is opened.
		Thread.sleep(1000);
		Assert.assertTrue(driver.getCurrentUrl().contains("/q2"));
		System.out.println("Q1 addition test is correct. 2 + 3 = 5");

		// Step 7: Perform Q2 subtraction automatically.
		driver.findElement(By.id("number1")).sendKeys("5");
		driver.findElement(By.id("number2")).sendKeys("3");
		driver.findElement(By.id("result")).sendKeys("2");
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		// Step 8: Check Q3 page is opened.
		Thread.sleep(1000);
		Assert.assertTrue(driver.getCurrentUrl().contains("/q3"));
		System.out.println("Q2 subtraction test is correct. 5 - 3 = 2");

		// Step 9: Perform Q3 multiplication automatically.
		driver.findElement(By.id("number1")).sendKeys("3");
		driver.findElement(By.id("number2")).sendKeys("4");
		driver.findElement(By.id("result")).sendKeys("12");
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		// Step 10: Check game is completed.
		Thread.sleep(1000);
		Assert.assertTrue(driver.getCurrentUrl().equals(BASE_URL + "/"));
		System.out.println("Q3 multiplication test is correct. 3 * 4 = 12");
		System.out.println("Complete STEM game functional test passed.");
	}

	@Test
	public void testWrongQ1AnswerShowsErrorMessage() throws Exception {

		// Open login page.
		driver.get(BASE_URL + "/login");

		// Login first.
		driver.findElement(By.id("username")).sendKeys("palak");
		driver.findElement(By.id("passwd")).sendKeys("palak_pass");
		driver.findElement(By.id("dob")).sendKeys("2000-01-01");
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		Thread.sleep(1000);

		// Enter wrong Q1 answer.
		driver.findElement(By.id("number1")).sendKeys("2");
		driver.findElement(By.id("number2")).sendKeys("3");
		driver.findElement(By.id("result")).sendKeys("9");
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		Thread.sleep(1000);

		// It should stay on Q1 and show error message.
		Assert.assertTrue(driver.getCurrentUrl().contains("/q1"));

		WebElement body = driver.findElement(By.tagName("body"));
		Assert.assertTrue(body.getText().contains("Wrong answer, try again."));

		System.out.println("Wrong answer test is correct. Error message displayed on Q1.");
	}
}