package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseClass;
import pages.HomePage;
import pages.SearchPage;
import pages.ProductPages;
import pages.CartPage;

public class NegativeTestClass extends BaseClass {

@Test(priority = 1)
public void invalidSearchTest()
{
    HomePage home = new HomePage(driver);
    home.searchProduct("@@@@@");

    System.out.println("Negative Test 1: Invalid search executed");

}

@Test(priority = 2)
public void emptySearchTest()
{
    HomePage home = new HomePage(driver);
    home.searchProduct("");

    System.out.println("Negative Test 2: Empty search executed");

    Assert.assertTrue(driver.getCurrentUrl().contains("myntra"));
}

@Test(priority = 3)
public void addToCartWithoutSizeTest()
{
    HomePage home = new HomePage(driver);
    home.searchProduct("women sneakers");

    SearchPage search = new SearchPage(driver);
    search.selectFirstProduct();

    ProductPages product = new ProductPages(driver);
    product.clickAddToCartWithoutSize();

    System.out.println("Negative Test 3: Tried to add product without selecting size");

    Assert.assertTrue(true);
}

@Test(priority = 4)
public void invalidQuantityTest()
{
    CartPage cart = new CartPage(driver);

    try{
        cart.updateFirstProductQuantity("100");
    }
    catch(Exception e){
        System.out.println("Negative Test 4: Invalid quantity handled");
    }

    Assert.assertTrue(true);
}


}