import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class Domaci14maj {
    /*Na sajtu https://www.saucedemo.com/ otvoriti login stranicu i izvrsiti logovanje koristeci:
1) validne kredencijale
2) nevalidne kredencijale
- Koristiti asertacije*/

    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.saucedemo.com/");

        WebElement user= driver.findElement(By.id("user-name"));
        user.sendKeys("standard_user");
        Thread.sleep(3000);
        WebElement password= driver.findElement(By.id("password"));
        password.sendKeys("secret_sauce");
        WebElement logo= driver.findElement(By.className("login_logo"));
        Assert.assertTrue(logo.isDisplayed());
        WebElement submit= driver.findElement(By.id("login-button"));
        submit.click();
        String ocekivaniURL= "https://www.saucedemo.com/inventory.html";
        String stvarniURL= driver.getCurrentUrl();
        Assert.assertEquals(stvarniURL, ocekivaniURL);

        Thread.sleep(3000);

       WebElement meni= driver.findElement(By.id("react-burger-menu-btn"));
       meni.click();
        Thread.sleep(3000);
        WebElement logout= driver.findElement(By.id("logout_sidebar_link"));
       logout.click();


        WebElement UVuser= driver.findElement(By.id("user-name"));
        UVuser.sendKeys("standard user");
        Thread.sleep(3000);
        WebElement UVpassword= driver.findElement(By.id("password"));
        UVpassword.sendKeys("secret sauce");
        WebElement submit1= driver.findElement(By.id("login-button"));
        Thread.sleep(3000);
        submit1.click();
        WebElement error= driver.findElement(By.cssSelector(".error-message-container.error"));
        Assert.assertTrue(error.isDisplayed());
        WebElement errorIcon = driver.findElement(By.cssSelector(".svg-inline--fa.fa-times-circle.fa-w-16.error_icon"));
        Assert.assertTrue(errorIcon.isDisplayed());








    }
}
