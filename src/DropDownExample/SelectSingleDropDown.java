package DropDownExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class SelectSingleDropDown {

    public static void main(String[] args) throws InterruptedException{

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.letskodeit.com/practice");
        driver.manage().window().maximize();

        WebElement dropDownElement = driver.findElement(By.id("carselect"));

        Select s = new Select(dropDownElement);

        Thread.sleep(2000);
        s.selectByIndex(2);

        Thread.sleep(2000);
        s.selectByValue("bmw");

        Thread.sleep(2000);
        s.selectByVisibleText("Benz");
    }
}
