package demo.wrappers;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Wrappers {
    WebDriver driver;

    public Wrappers(WebDriver driver){
        this.driver = driver;
    }
    /*
     * Write your selenium wrappers here
     */


     public  void clickElement(WebElement e){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(e));
            e.click();
            
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
     }

     public void sendText(WebElement e, String text){

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(e));
            e.clear();
            e.sendKeys(text);
            e.sendKeys(Keys.ENTER);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }

     }
}
