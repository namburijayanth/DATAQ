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

public class LAATte {
	WebDriver driver;
	@Test
	public void test() throws InterruptedException, IOException {
		driver=new ChromeDriver ();
		driver.manage().window().maximize();
		driver.get("http://54.86.214.141:8080/qa-hrms");
		driver.findElement(By.xpath("(//input[@aria-invalid='false'])[1]")).sendKeys("admin@dataqhrms.com");
		driver.findElement(By.xpath("(//input[@aria-invalid='false'])[2]")).sendKeys("EMe%mbGWC3");
		driver.findElement(By.xpath("//button[@type='button']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//p[text()='Attendance'])[1]")).click();
		driver.findElement(By.xpath("//button[@aria-label='Add New Attendance Record']")).click();
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		By arrow = By.xpath("//div[contains(@class,'MuiAutocomplete-endAdornment')]//button");
		wait.until(ExpectedConditions.elementToBeClickable(arrow)).click();
		By optionDQ009 = By.xpath("//li[@role='option' and normalize-space()='DQ-009']");
		wait.until(ExpectedConditions.visibilityOfElementLocated(optionDQ009));
		WebElement opt = wait.until(ExpectedConditions.elementToBeClickable(optionDQ009));
		Thread.sleep(3000);
		opt.click();
		Thread.sleep(2000);
//		datepicker
		driver.findElement(By.xpath("//button[@aria-label='Choose date']")).click();
		driver.findElement(By.xpath("(//button[@type='button'])[31]")).click();
		driver.findElement(By.xpath("(//div[@aria-haspopup='listbox'])[3]")).click();
//		lateatt
		driver.findElement(By.xpath("//li[@data-value='Late']")).click();
		driver.findElement(By.xpath("(//div[@role='combobox'])[4]")).click();
		driver.findElement(By.xpath("(//li[@aria-selected='false'])[3]")).click();
		driver.findElement(By.xpath("(//div[@role='combobox'])[5]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//li[@aria-selected='false'])[15]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		TakesScreenshot obj=(TakesScreenshot)driver;
		File file =obj.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file, new File("C:\\Users\\DELL\\eclipse-workspace\\Software\\Screenshots\\late.png"));
	}
}
