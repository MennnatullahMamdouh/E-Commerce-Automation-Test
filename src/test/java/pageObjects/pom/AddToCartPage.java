package pageObjects.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddToCartPage extends Base  {
    WebDriver driver;
    public AddToCartPage(WebDriver driver){
        super(driver);
    }
    @FindBy(xpath = "//span[text()='Add to Cart']")
    WebElement btnAddToCart;
    @FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']")
    WebElement msgSuccess;
    public void clickAddToCart(){
        btnAddToCart.click();
    }
    public String getSuccessMessage(){
        try{
            return (msgSuccess.getText());
        } catch (Exception e) {
            return (e.getMessage());
        }
    }
}
