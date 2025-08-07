package Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EndToEndFlow {
    public static void main(String[] args) {

        // 1.Launch browser and open login page
        WebDriver driver = new ChromeDriver();
        driver.get("www.icicibank.com");
        driver.manage().window().maximize();

        // 2.Enter username and password
        driver.findElement(By.id("username")).sendKeys("rahulmodi123");
        driver.findElement(By.id("password")).sendKeys("rahul123");

        //3.click on login button
        driver.findElement(By.id("loginbtn")).click();

        //4.wait until account summary is visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("account summary")));

        //5.Click on view Balance
        driver.findElement(By.id("view Balance")).click();

        //6.Capture and print the balance
        WebElement balanceElement = wait.until((ExpectedConditions.visibilityOfElementLocated(By.id("balanceamount"))));
        String balance = balanceElement.getText();
        System.out.println("Account Balance; " + balance);

        //7.Click "logout" and verify user lands back on login page
        driver.findElement(By.id("logout")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginbtn")));
        System.out.println("Logout successfully, backed on login page");

        //Close the browser
        driver.quit();





    }
}
