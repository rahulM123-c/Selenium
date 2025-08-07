package AlertHandle;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertExample {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.letskodeit.com/practice");
        driver.manage().window().maximize();

       WebElement alertBtn = driver.findElement(By.id("alertbtn"));
       alertBtn.click();

       Alert a = driver.switchTo().alert();  // what is downcasting here
       a.accept();

       //driver.close();
    }
}
