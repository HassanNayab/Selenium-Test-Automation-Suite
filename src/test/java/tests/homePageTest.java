package tests;

import base.baseTest;
import config.ConfigReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;
import pages.addProductCartPage;
import pages.homePage;
import pages.loginPage;
import pages.searchProductPage;

public class homePageTest extends baseTest {

    private static final Logger log = LoggerFactory.getLogger(homePageTest.class);

    @Test
    public void validateHomePageTitle() {
        homePage homepage = new homePage(driver);
        homepage.verifyPageTitle();
        homepage.loginBtnClick();
    }

    @Test
    public void validateLoginPage() throws InterruptedException {
        loginPage loginPage = new loginPage(driver, actions);
        String email = ConfigReader.getProperty("email");
        String password = ConfigReader.getProperty("password");
        loginPage.login(email, password);
        loginPage.loginBtnClick();
        loginPage.verify();

        //searchProductPage
        searchProductPage searchProduct = new searchProductPage (driver, actions);
        String productName = ConfigReader.getProperty("productName");
        searchProduct.enterProduct(productName);
//        searchProduct.verifyProduct();
//        searchProduct.clickProduct();
        String originalWindow = driver.getWindowHandle(); // Store the ID of the current original window.
        searchProduct.newWindow(originalWindow);

        //addProductCartPage
        addProductCartPage cart=new addProductCartPage(driver,actions);
        cart.clickAddToCart();
        cart.verifyCount();
        cart.logout(originalWindow);

    }
}