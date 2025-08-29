package magentosoftware;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class Magento {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Nandana\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://magento.softwaretestingboard.com/");
		
		driver.findElement(By.partialLinkText("Create an Account")).click();
		driver.findElement(By.xpath("//*[@id=\"firstname\"]")).sendKeys("Nandana");
		driver.findElement(By.xpath("//*[@id=\"lastname\"]")).sendKeys("V S");
		driver.findElement(By.xpath("//*[@id=\"email_address\"]")).sendKeys("vsnandana2001@gmail.com");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Nandana@1314");
		driver.findElement(By.xpath("//*[@id=\"password-confirmation\"]")).sendKeys("Nandama@1314");
		driver.findElement(By.linkText("Create an Account")).click();
	}

}
