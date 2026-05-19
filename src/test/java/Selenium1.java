import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Selenium1 {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        //postavlja se driver

        WebDriver driver = new ChromeDriver();
        //u ovoj komandi se kreira objekat sa kojim se radi i kome se daju komande

        //driver.get("http://www.google.com");

        driver.navigate().to("http://www.google.com");

        driver.manage().window().maximize();

        System.out.println(driver.getCurrentUrl());

        driver.navigate().to("http://www.youtube.com");
        System.out.println(driver.getCurrentUrl());
        driver.navigate().back();
        System.out.println(driver.getCurrentUrl());
        driver.navigate().forward();
        System.out.println(driver.getCurrentUrl());
        driver.navigate().refresh();

        driver.quit();









    }
}
