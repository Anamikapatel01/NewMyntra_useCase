package pages;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.BaseClass;
import utils.PriceUtils;

public class CartPage extends BaseClass {

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Quantity dropdown
    @FindBy(xpath="//div[contains(@class,'itemComponents-base-quantity')]")
    List<WebElement> quantityDropdowns;

    // Quantity options popup
    @FindBy(xpath="//div[@class='dialogs-base-display']")
    List<WebElement> quantityOptions;

    // Done button
    @FindBy(xpath="//div[normalize-space()='DONE']")
    WebElement doneBtn;

    // Unit Price (left product price)
    @FindBy(xpath="//div[contains(@class,'itemComponents-base-price')]")
    WebElement unitPrice;

    // Total price (right summary)
    @FindBy(xpath="//div[contains(@class,'priceDetail-base-total')]//span[contains(@class,'priceDetail-base-value')]")
    WebElement totalPrice;


    // Update quantity
    public void updateFirstProductQuantity(String qty) throws InterruptedException {

        quantityDropdowns.get(0).click();

        Thread.sleep(2000);

        for(WebElement q : quantityOptions)
        {
            if(q.getText().equals(qty))
            {
                ((JavascriptExecutor)driver).executeScript("arguments[0].click();", q);
                break;
            }
        }

        doneBtn.click();

        Thread.sleep(3000);
    }

    // Get Unit Price
    public int getUnitPrice()
    {
        String price = unitPrice.getText();
        return PriceUtils.convertPrice(price);
    }

    // Get Total Price
    public int getTotalPrice()
    {
        String price = totalPrice.getText(); 
        return PriceUtils.convertPrice(price);
    }

}