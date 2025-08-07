package AlertHandle;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConfirmAlertHandle {


    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.letskodeit.com/practice");
        driver.manage().window().maximize();

        WebElement alertBtn = driver.findElement(By.id("confirmbtn"));
        alertBtn.click();

        Alert a = driver.switchTo().alert();  // what is downcasting here
        Thread.sleep(3000);
        System.out.println(a.getText());
        a.dismiss();
        Thread.sleep(3000);



        driver.close();
    }
}