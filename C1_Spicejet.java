package com.assignment7;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class C1_Spicejet {

	WebDriver driver;
	String URL = "https://www.spicejet.com/";

	@BeforeTest
	public void Setup() {

		ChromeOptions options = new ChromeOptions();

		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.default_content_setting_values.geolocation", 2);

		options.setExperimentalOption("prefs", prefs);

		driver = new ChromeDriver(options);

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get(URL);
	}

	@Test
	public void Test() throws Exception {

		driver.findElement(By.xpath("//div[@data-testid='to-testID-origin']//input")).sendKeys("Delhi", Keys.ENTER);

		driver.findElement(By.xpath("//div[@data-testid='to-testID-destination']//input")).sendKeys("Mumbai",
				Keys.ENTER);

		driver.findElement(By.xpath("//div[text()='Departure Date']")).click();
		driver.findElement(By.cssSelector("div[class*='r-jwli3a']")).click();

		driver.findElement(By.xpath("//div[contains(@class,'r-1awozwy') and contains(@class,'r-18u37iz')]")).click();

		By adultPlusButton = By.xpath("(//div[@data-testid='Adult-testID-plus-one-cta'])[1]");

		for (int i = 1; i < 5; i++) {
			driver.findElement(adultPlusButton).click();
		}

		driver.findElement(By.xpath("//div[text()='Search Flight']")).click();

		Thread.sleep(10000);

		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);

		File des = new File("./Screenshots/" + System.currentTimeMillis() + ".png");
		java.nio.file.Files.copy(src.toPath(), des.toPath());

		System.out.println("Screenshot captured successfully");
	}
}
