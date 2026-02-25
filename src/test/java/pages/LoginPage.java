package pages;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import utility.Baseclass;

import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class LoginPage extends Baseclass {

    public static String firstName_txt="//input[@name='firstname']";
    public static String lastname_txt="//input[@name='lastname']";


    public static void launch_Application() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.techlistic.com/p/selenium-practice-form.html");
    }

    public static void enter_Usercredentials(){
        driver.findElement(By.xpath(firstName_txt)).sendKeys("Test");
        driver.findElement(By.xpath(lastname_txt)).sendKeys("tomcruise");
    }
}
