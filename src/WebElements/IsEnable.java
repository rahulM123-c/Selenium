package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnable {

    public static void main(String[] args) throws InterruptedException{

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.letskodeit.com/practice");
        driver.manage().window().maximize();

        WebElement textBox = driver.findElement(By.id("enabled-example-input"));
        WebElement enableButton =   driver.findElement(By.id("enabled-button"));
        WebElement disableButton =   driver.findElement(By.id("disabled-button"));

        System.out.println(textBox.isEnabled());
        disableButton.click();
        System.out.println(textBox.isEnabled());
        enableButton.click();
        //System.out.println(textBox.isEnabled());


        //Thread.sleep(5000);

       // driver.close();

    }
}
