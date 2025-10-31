package org.ictkerala.drag;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FileUpload {

	public static void main(String[] args) {
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--start-maximized");
		options.addArguments("--disable-notifications");
				
		WebDriver driver=new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/upload-download");
		
		String filePath="C:\\Users\\sayoojya\\OneDrive\\Desktop\\SDETCourse\\Selenium\\File.txt";
		WebElement upLoad=driver.findElement(By.id("uploadFile"));
		upLoad.sendKeys(filePath);
		WebElement t=driver.findElement(By.id("uploadedFilePath"));
		String s=t.getText();
		System.out.println(s);
		
	}

}
