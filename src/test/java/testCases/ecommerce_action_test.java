package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.pom.AddToCartPage;
import pageObjects.pom.HomePage;
import pageObjects.pom.LoginPage;
import pageObjects.pom.SearchPage;
import testBase.baseTest;

public class ecommerce_action_test extends baseTest {

    @Test
    public void verifyActionsSteps(){
        HomePage hp = new HomePage(driver);
        hp.clickMyAccount();
        hp.clickLogin();

        LoginPage lp = new LoginPage(driver);
        lp.setTxtEmail("nana111@gmail.com");
        lp.setTxtPassword("Mm#123456");
        lp.clickBtnLogin();

        SearchPage sp = new SearchPage(driver);
        sp.setSearchItem("iphone");
        sp.clickSearch();

        AddToCartPage ap = new AddToCartPage(driver);
        ap.clickAddToCart();
       String msgVerification = ap.getSuccessMessage();
        Assert.assertTrue(msgVerification.contains("Success"),"Success text does not appear");
        System.out.println(ap.getSuccessMessage());
    }

}
