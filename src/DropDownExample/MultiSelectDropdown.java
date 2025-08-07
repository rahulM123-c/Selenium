package DropDownExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectDropdown {
    public static void main(String[] args)throws  InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.letskodeit.com/practice");
        driver.manage().window().maximize();

        WebElement dropdownElement = driver.findElement(By.id("multiple-select-example"));

        Select s = new Select(dropdownElement);

        Thread.sleep(2000);
        s.selectByIndex(1);

        Thread.sleep(2000);
        s.selectByValue("apple");

        Thread.sleep(2000);
        s.selectByVisibleText("Peach");


        s.deselectAll();

    }

}
