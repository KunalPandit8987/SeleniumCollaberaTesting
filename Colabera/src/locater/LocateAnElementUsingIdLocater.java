package locater;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocateAnElementUsingIdLocater {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.actitime.com/login.do");
		WebElement usernameTextField=driver.findElement(By.id("FirstName"));
		usernameTextField.sendKeys("Ayush");
		driver.findElement(By.id("LastName")).sendKeys("Abcd123");
		driver.findElement(By.id("Email")).sendKeys("ayushtripathi@gmail.com");
		driver.findElement(By.xpath("//span[text()=\"Let's Go\"]")).click();
	

	}

}
