package com.amazon.stepDefinition;

import java.awt.AWTException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class mobile { 
	@DataProvider(name="mobile")
	public Object mobilename() {
		return new Object[][] {{"realme"}};

	}
	public static WebDriver driver;
	private static long start;
	@BeforeClass
	public  static void browserlaunch() {
		
		WebDriverManager.chromedriver().setup();
		 driver = new ChromeDriver();
	
	}
		

	
	
		@AfterClass
		public static void quit() throws InterruptedException {
			Thread.sleep(1000);
//		 if (driver != null) {
//		            driver.quit();
		            System.out.println("Browser Closed");
		 }
			 
		
			 
			 @BeforeMethod
			public void startingTime() {
			 start = System.currentTimeMillis();
			
		}
		@AfterMethod
		public void endTime() {
			long end = System.currentTimeMillis();
			System.out.println("Time taken is  " +(end-start));
			
			
			
		}
		
		@Test(priority=1)
		public  void login(String url) throws InterruptedException {
			driver.get("https://www.flipkart.com/");
			driver.manage().window().maximize();
				
		Actions a = new Actions(driver);
			WebElement closeBtn = driver.findElement(By.xpath("//div//span[@role='button']"));
		a.click(closeBtn).perform();
			System.out.println("Login popup closed");
			Thread.sleep(5000);
		}
		
		@Test(priority=2,dataProvider="mobile")
		public void search(String name) throws AWTException, InterruptedException, IOException {
			WebElement search = driver.findElement(By.xpath("(//input[@placeholder='Search for Products, Brands and More'])[1]"));
		
		String captureText = search.getAttribute("value");
		System.out.println("captured Text " +captureText);
		search.sendKeys(name,Keys.ENTER);

		
		
		
		File f = new File("C:\\Users\\haris\\OneDrive\\Desktop\\1.xlsx");
		FileOutputStream f1 = new FileOutputStream(f); 
		
		Workbook book = new XSSFWorkbook();
		Sheet sheet = (Sheet) book.createSheet("Test");
		Row row = sheet.createRow(0);
	    Cell cell = row.createCell(0);
	    cell.setCellValue(captureText);
	    
	    book.write(f1);
	    f1.close();
	    book.close();

	    System.out.println("Text stored in Excel successfully!");
		
		}
		
		@Test(priority=3)
		public void choose() throws InterruptedException {
			Actions a1 = new Actions(driver);
			WebElement mobile = driver.findElement(By.xpath("//div[contains(text(),'realme Narzo 80 Lite 4G (Obsidian Black, 64 GB)')]"));
			a1.moveToElement(mobile).click().perform();		
		}
		
		@Test(priority=4)
		public void windowHandle() {
			
			String parentWindow = driver.getWindowHandle();
			
			WebElement product = driver.findElement(By.xpath("//div[contains(text(),'realme Narzo 80 Lite 4G')]"));
			
			Set<String> allWindows = driver.getWindowHandles();
			System.out.println(allWindows);
			for (String Window : allWindows) {
				if(!parentWindow.equals(Window)) {
					driver.switchTo().window(Window);
					System.out.println("switched to product window");
					
//					 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			            WebElement title = driver.findElement(By.xpath("//div//h1[contains(text(),'realme Narzo 80 Lite 4G')]"));
										
					String name = title.getText();
					System.out.println("product name is " +name);
					
					Assert.assertEquals(name, "realme Narzo 80 Lite 4G (Obsidian Black, 64 GB) (4 GB RAM)");
					
					driver.close();
					driver.switchTo().window(parentWindow);
					
				}
				
			}
			
			
			
		}
		
		@Test(priority=5)
		public void screenShot() throws IOException {
			JavascriptExecutor ss = (JavascriptExecutor)driver;
			
			WebElement element = driver.findElement(By.xpath("//div[contains(text(),'realme Narzo 80 Lite 4G (Obsidian Black, 64 GB)')]"));
			ss.executeScript("arguments[0].scrollIntoView(true)", element);
			
			TakesScreenshot ss1 = (TakesScreenshot)driver;
			File src = ss1.getScreenshotAs(OutputType.FILE);
			File target = new File("C:\\Users\\haris\\eclipse-workspace\\BrowserlaunchDependency\\target.page.png");
			FileUtils.copyFile(src, target);
			
			SoftAssert s = new SoftAssert();
			s.assertEquals("harish", "nelson");
			
		}
		
	

}
