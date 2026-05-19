import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class Zadatak7 {
    WebDriver driver;
    WebDriverWait wait;
    //Testirati login, logout i neuspesan login sa zakljucanim korisnikom na https://www.saucedemo.com/
    @BeforeClass
    public void setup(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    @BeforeMethod
    public void pagesetup(){

        driver.navigate().to("https://www.saucedemo.com/");
    }
    @Test(priority = 1)
    public void login() throws InterruptedException {
        WebElement username= driver.findElement(By.id("user-name"));
        WebElement password= driver.findElement(By.id("password"));
        WebElement submit= driver.findElement(By.id("login-button"));

        username.clear();
        username.sendKeys("standard_user");
        password.clear();
        password.sendKeys("secret_sauce");
        submit.click();
        Thread.sleep(3000);

        WebElement mainpage=driver.findElement(By.id("inventory_container"));
        Assert.assertTrue(mainpage.isDisplayed());}

    @Test(priority = 2)
    public void logout() throws InterruptedException {
        WebElement username= driver.findElement(By.id("user-name"));
        WebElement password= driver.findElement(By.id("password"));
        WebElement submit= driver.findElement(By.id("login-button"));

        username.clear();
        username.sendKeys("standard_user");
        password.clear();
        password.sendKeys("secret_sauce");
        submit.click();
        WebElement meni = driver.findElement(By.id("react-burger-menu-btn"));
        WebElement logout = driver.findElement(By.id("logout_sidebar_link"));
        Thread.sleep(3000);
        meni.click();
        Thread.sleep(3000);
        logout.click();

        WebElement loginpage= driver.findElement(By.className("login_container"));
        Assert.assertTrue(loginpage.isDisplayed());
        String expectedurl= "https://www.saucedemo.com/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedurl);
        }
    @Test(priority = 3)
    public void lockedOutUserCannotLogin() {
        WebElement username= driver.findElement(By.id("user-name"));
        WebElement password= driver.findElement(By.id("password"));
        WebElement submit= driver.findElement(By.id("login-button"));

        username.clear();
        username.sendKeys("locked_out_user");
        password.clear();
        password.sendKeys("secret_sauce");
        submit.click();

        WebElement errorMessage = driver.findElement(By.cssSelector(".error-message-container.error"));
        Assert.assertTrue(errorMessage.isDisplayed());}
    @AfterMethod
    public void clearCookies() {
        driver.manage().deleteAllCookies();
    }





}
