package pages;


import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;

import utils.WaitUtils;

public class SearchPage {

    WebDriver driver;

    public SearchPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="(//li[contains(@class,'product-base')])[1]")
    WebElement firstProduct;

    public void selectFirstProduct() {

        WaitUtils.waitForElementClickable(driver, firstProduct);

        firstProduct.click();

        // switch to product tab
        Set<String> windows = driver.getWindowHandles();

        for(String window : windows) {

            driver.switchTo().window(window);
        }
    }
}