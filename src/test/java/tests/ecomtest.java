package tests;

import base.basefile;
import logins.AddToCart;
import logins.loginpage;
import org.testng.annotations.Test;

public class ecomtest extends basefile {


    //login page
    @Test
    public void addtocatflow() throws InterruptedException {
        loginpage p1 = new loginpage(driver);
        p1.login("standard_user","secret_sauce");

        AddToCart a1 = new AddToCart(driver);
        a1.PRODUCTADD();
        Thread.sleep(3000);
        a1.ADDToCart();
    }


}
