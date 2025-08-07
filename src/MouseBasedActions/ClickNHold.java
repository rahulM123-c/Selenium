package MouseBasedActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class ClickNHold {

    public static void main(String[] args) throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.get("https://selenium08.blogspot.com/2020/01/click-and-hold.html");
        driver.manage().window().maximize();

        WebElement elementA= driver.findElement(By.xpath("//li[text()='A']"));

        Actions a = new Actions(driver);
        a.clickAndHold(elementA);
        a.pause(Duration.ofSeconds(15))
        .release(elementA);
        a.build();
        a.perform();


        Thread.sleep(4000);

        driver.close();
    }
}
