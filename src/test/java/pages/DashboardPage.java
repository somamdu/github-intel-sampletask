package pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utility.Baseclass;

import java.util.Set;

public class DashboardPage  extends Baseclass {

    public static String gender_radiobtn="//input[@id='sex-0']";
    public static String experience_radiobtn="//input[@id='exp-3']";
    public static String datepicker_txt="//input[@id='datepicker']";
    public static String profession_chkbox="//input[@id='profession-0']";
    public static String tools_chkbox="//input[@id='tool-2']";
    public static String text_string="//h3[normalize-space()='Demo Automation Practice Form']";


    public  static void enter_personaldetails(){

        driver.findElement(By.xpath(gender_radiobtn)).click();
        driver.findElement(By.xpath(experience_radiobtn)).click();
        driver.findElement(By.xpath(datepicker_txt)).sendKeys("25/02/26");
        driver.findElement(By.xpath(profession_chkbox)).click();
        driver.findElement(By.xpath(tools_chkbox)).click();
    }

    public static  void validate_title(){
        String actualTitle = driver.findElement(By.xpath(text_string)).getText();
        System.out.println(actualTitle);
        Assert.assertEquals("Demo Automation Practice Form", actualTitle);
        driver.close();

    }

}
