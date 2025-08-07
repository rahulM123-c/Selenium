package selenium_practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class ImpMethods {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.hotstar.com/in/home");

        List<WebElement> allElements = driver.findElements(By.tagName("div"));

        /*String url=driver.getCurrentUrl();
        String title=driver.getTitle();
        String vps=driver.getPageSource();*/



        System.out.println(allElements.size());


    }
}
