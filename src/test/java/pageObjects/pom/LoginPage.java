package pageObjects.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends Base{
    WebDriver driver;
    public LoginPage(WebDriver driver){
        super(driver);
    }
    @FindBy(id = "input-email")
    WebElement txtEmail;
    @FindBy(id = "input-password")
    WebElement txtPassword;
    @FindBy(xpath = "//input[@value='Login']")
    WebElement btnLogin;
    public void setTxtEmail(String emailAddress){
        txtEmail.sendKeys(emailAddress);
    }
    public void setTxtPassword(String password){
        txtPassword.sendKeys(password);
    }
    public void clickBtnLogin(){
        btnLogin.click();
    }
}
