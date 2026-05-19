import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak2 {
    static void main(String[] args) {
//Otvoriti browser i jos 5 tabova
//Na svakom tabu otvoriti URL po zelji
//Zatvoriti sve tabove osim onog gde je otvoren Google

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("http://www.google.com");

        JavascriptExecutor js= (JavascriptExecutor) driver;
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");

        ArrayList<String> lista= new ArrayList<>(driver.getWindowHandles());

        driver.switchTo().window(lista.get(1));
        driver.navigate().to("https://www.w3schools.com/");

        driver.switchTo().window(lista.get(2));
        driver.navigate().to("https://www.w3schools.com/");

        driver.switchTo().window(lista.get(3));
        driver.navigate().to("https://www.w3schools.com/");

        driver.switchTo().window(lista.get(4));
        driver.navigate().to("https://www.w3schools.com/");

        driver.switchTo().window(lista.get(5));
        driver.navigate().to("https://www.w3schools.com/");

      /* driver.close();
        driver.switchTo().window(lista.get(1));
        driver.close();
        driver.switchTo().window(lista.get(2));
        driver.close();
        driver.switchTo().window(lista.get(3));
        driver.close();
        driver.switchTo().window(lista.get(4));
        driver.close();

       for (int i=1; i< lista.size(); i++){
           driver.switchTo().window(lista.get(i));
           driver.close();
       }*/

        for (int i=1; i< lista.size(); i++){
            driver.switchTo().window(lista.get(i));
            if (!driver.getCurrentUrl().contains("google"))
            {driver.close();}
        }














    }
}
