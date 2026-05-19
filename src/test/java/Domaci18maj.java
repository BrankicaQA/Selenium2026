import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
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
    driver= new ChromeDriver;
    wait= new WebDriverWait(driver, Duration.ofSeconds(20));
    driver.manage().window().maximize();}

    @BeforeMethod
    public void pagesetup(){
        driver.navigate().to("https://practice.expandtesting.com/login");
    }
    @Test
    public void register(){

    }





}
