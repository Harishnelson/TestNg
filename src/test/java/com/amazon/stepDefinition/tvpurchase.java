package com.amazon.stepDefinition;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;



import io.github.bonigarcia.wdm.WebDriverManager;

public class tvpurchase {
private static WebDriver driver;
private static long start;

@BeforeClass(groups="default")
public static void browserLaunch() {
	WebDriverManager.chromedriver().setup();
	driver = new ChromeDriver();
}

@AfterClass
public static void quit() {
//	if(driver!= null) {
//		driver.quit();
//	}
	System.out.println("browser closed");
}


@BeforeMethod
public void methodStarts() { 
	 start = System.currentTimeMillis();
	System.out.println("method starts");
}
@AfterMethod
public void methodEnds() {
	long end = System.currentTimeMillis();
	
	System.out.println("method ends " + (end-start));
}

@Test(priority=1,groups="smoke")
	public  void amazonlogin() throws AWTException, InterruptedException {
	driver.get("https://www.amazon.in/s?k=join+amazon+prime&adgrpid=1327112148528381&hvadid=82944775541359&hvbmt=bb&hvdev=c&hvlocphy=148771&hvnetw=o&hvqmt=b&hvtargid=kwd-82945393014646%3Aloc-90&hydadcr=5626_2377281&mcid=3861a9d242543041b997efa1f39279d3&msclkid=7629976274cd1a7af22ffea3755e04a9&tag=msndeskstdin-21&ref=pd_sl_9ntprzamt3_b");
		WebElement search = driver.findElement(By.xpath("//input[@placeholder=\"Search Amazon.in\"]"));
		Actions a = new Actions(driver);
		Robot r = new Robot();
		Thread.sleep(3000);
	String text = search.getAttribute("value");
	System.out.println("text" +text);
		a.doubleClick(search).perform();
		r.keyPress(KeyEvent.VK_BACK_SPACE);
		r.keyRelease(KeyEvent.VK_BACK_SPACE);
		search.sendKeys("SamsungTv",Keys.ENTER);
	}

@Test(priority=2,groups="smoke")
public  void product() {
	
	WebElement remote= driver.findElement(By.xpath("(//span[contains(text(),'Compatible with Samsung TV Remote Control Original Model RM-L1811 Suitable for Smart 4K Full HD QLED Televisions Non Voice Command-Pairing Not Required-Match Key by Key with Original Remote')])[1]"));
	remote.click();
	

		System.out.println("product Window");
		
	}

@Test(priority=3,groups="smoke",retryAnalyzer =retry.class)
public  void productName() throws IOException {
	
	WebElement id = driver.findElement(By.xpath("//div[@id='titleSection']"));
	String id1 = id.getText();
	File f = new File("C:\\Users\\haris\\OneDrive\\Desktop\\1.xlsx");
	FileOutputStream f1= new FileOutputStream(f);
	
	Workbook book = new XSSFWorkbook();
	Sheet sheet = book.createSheet();
	Row row = sheet.createRow(1);
	Cell cell = row.createCell(0);
	cell.setCellValue(id1);
	
	book.write(f1);
	f1.close();
	book.close();
	
	System.out.println("id copied to sheet"  +id1);
	
	
	
}
@Test(priority=4)
public  void method4() {
	System.out.println("method starts");
	
}
@Test(priority=5)
public  void method5() {
	System.out.println("method starts");
	
}
	
}
