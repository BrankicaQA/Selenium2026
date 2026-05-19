import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak3b {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.bing.com");

//Otici na neki pretrazivac
//Zatim ukucati "Wikipedia" u polje za pretragu
//Odraditi pretragu i otvoriti stranicu
//Na stranici Wikipedia pretraziti "Nikola Tesla"

        WebElement search= driver.findElement(By.id("sb_form_q"));
       search.sendKeys("Wikipedia");

       WebElement lupica = driver.findElement(By.id("search_icon"));
       lupica.click();


       WebElement wiki = driver.findElement(By.linkText("Wikipedia - Wikipedia"));
       wiki.click();

        ArrayList<String> tabovi = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabovi.get(1));
        WebElement pretraziWiki= driver.findElement(By.id("searchInput"));
        pretraziWiki.sendKeys("Nikola Tesla");

        WebElement lupawiki = driver.findElement(By.cssSelector(".sprite.svg.search.icon"));
        lupawiki.click();

















    }
}
