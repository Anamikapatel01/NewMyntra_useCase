package tests;

import org.testng.Assert;
import org.testng.annotations.Test;


import pages.CartPage;
import pages.HomePage;
import Base.BaseClass;
import pages.SearchPage;
import utils.PriceUtils;
import pages.ProductPages;

public class TestClass extends BaseClass {

	
    @Test
    public void addProductToCartTest() throws InterruptedException {


    	logg.info("Women Sneakers is searching");
    	HomePage home = new HomePage(driver);
		home.searchProduct("women Sneakers");
		
		
        // Click first product
		logg.info("Clicking on the first product");
        SearchPage search = new SearchPage(driver);
        search.selectFirstProduct();

        // Product page actions
        
        ProductPages product = new ProductPages(driver);
        logg.info("Available product is adding to the cart");
        product.selectSizeAndAddToCart();
        
        
        product.openCartPage();
        
        CartPage cart = new CartPage(driver);

        // ✅ Capture unit price BEFORE changing quantity
        int unitPrice = cart.getUnitPrice();

        // Now increase quantity
        cart.updateFirstProductQuantity("10");

        // Capture total price after quantity change
        int totalPrice = cart.getTotalPrice();

        int updatedTotal = PriceUtils.calculateTotal(unitPrice, 10);

        System.out.println("Unit Price Text = " + unitPrice);
        System.out.println("Total Price Text = " + totalPrice);
        System.out.println("Expected Total = " + updatedTotal);

   
        Assert.assertNotEquals(totalPrice, updatedTotal);
    }
}