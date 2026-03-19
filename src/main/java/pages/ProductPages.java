package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;

import utils.WaitUtils;

public class ProductPages {

    WebDriver driver;

    public ProductPages(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // all size buttons
    @FindBy(xpath="//div[@class='size-buttons-size-buttons']//button")
    List<WebElement> sizes;

    @FindBy(xpath="//div[contains(text(),'ADD TO BAG')]")
    WebElement addToBag;

    @FindBy(xpath="//span[contains(text(),'Bag')]")
    WebElement bag;

    public void selectSizeAndAddToCart() {

        for(WebElement size : sizes) {

            if(size.isEnabled()) {

                size.click();

                WaitUtils.waitForElementClickable(driver, addToBag);

                addToBag.click();

                break;
            }
        }
    }
    
//    for negative test case
    public void clickAddToCartWithoutSize()
    {
        WaitUtils.waitForElementClickable(driver, addToBag);

        addToBag.click();
    }

    public void openCartPage() {

        WaitUtils.waitForElementClickable(driver, bag);

        bag.click();
    }
}