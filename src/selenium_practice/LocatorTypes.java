package selenium_practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorTypes {
    public static void main(String[] args) throws InterruptedException{

        WebDriver driver = new ChromeDriver();
        driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
        driver.manage().window().maximize();

         //driver.findElement(By.linkText("Create a new account")).click();
        //driver.findElement(By.cssSelector("input#login1")).sendKeys("rahul1232");
//Following method
        driver.findElement(By.xpath("//input[@id='login1']//following::div[2]"));

        //Ancestor method
        driver.findElement(By.xpath("//input[@id='login1']//ancestor::div[8]"));


        Thread.sleep(3000);

        driver.close();

    }


}
