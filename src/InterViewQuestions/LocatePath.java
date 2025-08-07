package InterViewQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatePath {
    public static void main(String[] args) {


        WebDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com/login.php");
        driver.findElement(By.id("email")).sendKeys("8982472797");
        driver.findElement(By.id("pass")).sendKeys("Rahul@123");
        driver.findElement(By.id("loginbutton")).click();

    }
}