import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Zadatak5 {
    // Ulogovati se na wordpress i proverite da li ste ulogovani na vas nalog

    static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://wordpress.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement login = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Log in")));
        login.click();
        String username= "brankica.stojanovic90@gmail.com";
        String lozinka= "ITBootcamp";


        WebElement userName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("usernameOrEmail")));
        userName.sendKeys("brankica.stojanovic90@gmail.com");

        WebElement continueBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
        continueBtn.click();

        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
        password.sendKeys("ITBootcamp");

        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
        loginButton.click();

        WebElement account = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("masterbar__item-content")));
Assert.assertTrue((account.isDisplayed()));

        String nalog= "https://wordpress.com/sites";









    }
}
