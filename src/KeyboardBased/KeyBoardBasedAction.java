package KeyboardBased;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardBasedAction {

    public static void main(String[] args) throws  InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();

        WebElement searchTextBox = driver.findElement(By.name("q"));

        Actions actions = new  Actions(driver);

        actions.moveToElement(searchTextBox)
                .click(searchTextBox)
                .keyDown(Keys.SHIFT)
                .sendKeys("t shirt")
                .keyDown(Keys.SHIFT)
                .sendKeys(Keys.ENTER)
                .build()
                .perform();

        Thread.sleep(3000);

        driver.close();
    }
}
