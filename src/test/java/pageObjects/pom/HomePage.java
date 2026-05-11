package pageObjects.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends Base {
    WebDriver driver;
    public HomePage(WebDriver driver){
        super(driver);
    }
    @FindBy(xpath = "//a[@title='My Account']")
    WebElement lnkMyAccount;
    @FindBy(xpath = "//a[@href=\"https://tutorialsninja.com/demo/index.php?route=account/login\"]")
    WebElement lnkLogin;
    public void clickMyAccount(){
        lnkMyAccount.click();
    }
    public void clickLogin(){
        lnkLogin.click();
    }
}
