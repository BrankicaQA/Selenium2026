import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.time.Duration;
import java.util.ArrayList;

import static org.testng.Assert.assertEquals;

public class Ddomaci15maj {
    static void main(String[] args) {
        //Testirati dodavanje knjige u korpu i da li se knjiga obrise kada obrisete kolacice.

        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.amazon.com/Selenium-Framework-Design-Data-Driven-Testing/dp/1788473574/ref=sr_1_2?dchild=1&keywords=selenium+test&qid=1631829742&sr=8-2");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

    WebElement cartbutton= driver.findElement(By.id("add-to-cart-button"));
    cartbutton.click();

        Assert.assertTrue(driver.getPageSource().contains("Selenium Framework Design"));

        WebElement confiramtiontext= driver.findElement(By.className("a-fixed-left-grid"));
        Assert.assertTrue(confiramtiontext.isDisplayed());

        WebElement cartbox= driver.findElement(By.id("sc-buy-box-ptc-button"));
        Assert.assertTrue(cartbox.isDisplayed());

        driver.manage().deleteAllCookies();
        driver.navigate().refresh();

        WebElement cartCount = driver.findElement(By.id("nav-cart-count"));
        Assert.assertEquals(cartCount.getText(), "0", "Korpa nije prazna!");


    }
}
