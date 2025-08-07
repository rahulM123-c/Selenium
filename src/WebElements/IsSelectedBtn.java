package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelectedBtn {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.letskodeit.com/practice");
        driver.manage().window().maximize();

        WebElement BMWradioBtn = driver.findElement(By.id("bmwradio"));

        System.out.println(BMWradioBtn.isSelected());
        BMWradioBtn.click();
        System.out.println(BMWradioBtn.isSelected());


    }
}
