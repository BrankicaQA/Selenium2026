import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Zadatak4 {
    static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com/");

        /*Zadatak 4
Na linku https://practicetestautomation.com/ otici do login stranice,
uradite log in i dodajte asertacije*/

        WebElement practice= driver.findElement(By.id("menu-item-20"));
        practice.click();

        WebElement log= driver.findElement(By.linkText("Test Login Page"));
        log.click();

        WebElement user= driver.findElement(By.id("username"));
        user.sendKeys("student");
        WebElement password= driver.findElement(By.id("password"));
        password.sendKeys("Password123");
        WebElement submit= driver.findElement(By.id("submit"));
        submit.click();


        String ocekivaniURL= "https://practicetestautomation.com/logged-in-successfully/";
        String stvarniURL= driver.getCurrentUrl();
        Assert.assertEquals(stvarniURL, ocekivaniURL);

        WebElement pageImage= driver.findElement(By.className("custom-logo"));
        Assert.assertTrue(pageImage.isDisplayed());

        WebElement postTitle= driver.findElement(By.className("post-title"));
        Assert.assertEquals(postTitle.getText(), "Logged In Successfully");










    }
}
