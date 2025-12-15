package ADMIN;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Hattendence {
	WebDriver driver;
	@Test
	public void test1() throws InterruptedException, IOException {
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://54.86.214.141:8080/qa-hrms");
		driver.findElement(By.xpath("(//input[@aria-invalid='false'])[1]")).sendKeys("admin@dataqhrms.com");
		driver.findElement(By.xpath("(//input[@aria-invalid='false'])[2]")).sendKeys("EMe%mbGWC3");
		driver.findElement(By.xpath("//button[@type='button']")).click();
		Thread.sleep(3000);
		//Attendance  button click
		driver.findElement(By.xpath("(//*[@aria-hidden='true'])[3]")).click();
		driver.findElement(By.xpath("//button[@aria-label='Add New Attendance Record']")).click();
		Thread.sleep(2000);
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		By arrow = By.xpath("//div[contains(@class,'MuiAutocomplete-endAdornment')]//button");
		wait.until(ExpectedConditions.elementToBeClickable(arrow)).click();
		By optionDQ018 = By.xpath("//li[@role='option' and normalize-space()='DQ-018']");
		wait.until(ExpectedConditions.visibilityOfElementLocated(optionDQ018));
		WebElement opt = wait.until(ExpectedConditions.elementToBeClickable(optionDQ018));
		Thread.sleep(3000);
		opt.click();
		//date picker
		driver.findElement(By.xpath("//button[@aria-label='Choose date']")).click();
		driver.findElement(By.xpath("(//button[@type='button'])[31]")).click();
		driver.findElement(By.xpath("(//div[@aria-haspopup='listbox'])[3]")).click();
		//present 
		//		driver.findElement(By.xpath("//li[@data-value='Present']")).click();
		//		driver.findElement(By.xpath("//li[@data-value='Late']")).click();
		driver.findElement(By.xpath("//li[@data-value='Half Day']")).click();
		driver.findElement(By.xpath("(//div[@role='combobox'])[4]")).click();
		driver.findElement(By.xpath("//li[@data-value='06:00']")).click();
		driver.findElement(By.xpath("(//div[@role='combobox'])[5]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//li[@aria-selected='false'])[15]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		TakesScreenshot obj=(TakesScreenshot)driver;
		File file =obj.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file, new File("C:\\Users\\DELL\\eclipse-workspace\\Software\\Screenshots\\hal.png"));
		

	}

}



