package logins;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddToCart {

    WebDriver driver ;

    By saucebag = By.xpath("//div[text()='Sauce Labs Backpack']");
    By saucebaginside = By.id("add-to-cart");

    By addToCartButton = By.xpath("//button[contains(text(),'Add to cart')]");

    public  AddToCart(WebDriver driver){
        this.driver = driver ;
    }

    public void PRODUCTADD() throws InterruptedException {
        driver.findElement(saucebag).click();
        Thread.sleep(3000);
        driver.findElement(saucebaginside).click();
    }

    public void ADDToCart(){
       driver.findElement(addToCartButton).click();
    }
}
