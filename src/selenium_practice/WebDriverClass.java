package selenium_practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverClass {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://infinity.icicibank.com/corp/AuthenticationController?FORMSGROUP_ID__=AuthenticationFG&__START_TRAN_FLAG__=Y&FG_BUTTONS__=LOAD&ACTION.LOAD=Y&AuthenticationFG.LOGIN_FLAG=1&BANK_ID=ICI");


        WebElement usernameTextBox=driver.findElement(By.xpath("//input[@id='DUMMY1']"));
        usernameTextBox.click();
        usernameTextBox.sendKeys("582345409");

        WebElement passwordTextBox =driver.findElement(By.xpath("//input[contains(@class, 'login-input-password')]"));
        passwordTextBox.sendKeys("Rahul@123");




        Thread.sleep(3000);
        driver.close();

    }




}
