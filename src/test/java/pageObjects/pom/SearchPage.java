package pageObjects.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchPage extends Base {
    WebDriver driver;
    public SearchPage(WebDriver driver){
        super(driver);
    }
    @FindBy(xpath = "//input[@name='search']")
    WebElement txtSearchItem;
    @FindBy(xpath = "//button[@class='btn btn-default btn-lg']")
    WebElement btnSearch;
    public void setSearchItem(String searchItem){
        txtSearchItem.sendKeys(searchItem);
    }
    public void clickSearch(){
        btnSearch.click();
    }
}
