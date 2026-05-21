import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class Domaci18maj {
    /*https://practice.expandtesting.com/login
Odraditi registraciju i login koristecu anotacije*/
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup(){
        WebDriverManager.chromedriver().setup();
    driver= new ChromeDriver();
    wait= new WebDriverWait(driver, Duration.ofSeconds(20));
    driver.manage().window().maximize();}

    @BeforeMethod
    public void pagesetup(){


    }
    @Test
    public void register() throws InterruptedException {
        driver.navigate().to("https://practice.expandtesting.com/register");
        WebElement username= driver.findElement(By.id("username"));
        username.sendKeys("practice");
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("SuperSecretPassword!");
        WebElement confirm= driver.findElement(By.id("confirmPassword"));
        confirm.sendKeys("SuperSecretPassword!");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement registerButton= wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".btn.btn-bg.btn-primary.d-block.w-100")));
        registerButton.click();


        WebElement successMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("flash-message")));
        Assert.assertTrue(successMsg.getText().contains("Successfully registered"));
    }

    @Test(priority = 2)
    public void login() throws InterruptedException {
        driver.navigate().to("https://practice.expandtesting.com/login");
        WebElement username =  driver.findElement(By.id("username"));
        username.clear();
       username.sendKeys("practice");
       WebElement password= driver.findElement(By.id("password"));
       password.clear();
        password.sendKeys("SuperSecretPassword!");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement loginButton = wait.until(
               ExpectedConditions.elementToBeClickable(By.id("submit-login")));
       loginButton.click();

        WebElement welcomeMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash-message")));
        Assert.assertTrue(welcomeMsg.getText().contains("You logged into a secure area!"));
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
    }










}
