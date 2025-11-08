package logins;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class loginpage {

    WebDriver driver ;

    By username = By.xpath("//input[@id=\"user-name\"]");
    By password = By.id("password");
    By submit   = By.id("login-button");

    public  loginpage(WebDriver driver){
        this.driver = driver ;
        System.out.println("driver::"+driver);
    }

    public void login(String user , String pass) throws InterruptedException {
        System.out.println("inside login");
        Thread.sleep(3000);
       driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(submit).click();

    }
}
