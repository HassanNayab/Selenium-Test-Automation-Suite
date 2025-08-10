package pages;

import config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import javax.swing.*;

public class addProductCartPage {
    WebDriver driver;
    Actions actions;

    @FindBy(xpath="//button[text()='Add to cart']")
    WebElement addToCart;

    @FindBy(className="cart-count-icon")
    WebElement count;

    @FindBy(xpath="//a[text()='Log out']")
    WebElement logout;

    public addProductCartPage(WebDriver driver, Actions actions)
    {
        this.driver=driver;
        this.actions=actions;
        PageFactory.initElements(driver,this);
    }

    public void clickAddToCart()
    {
        actions.moveToElement(addToCart).click().perform();
    }

    public void verifyCount()
    {
        String countItem=count.getText();
        System.out.println(countItem);
        Assert.assertNotEquals(countItem, "0", "cart is Empty");
    }
    public void logout(String originalWindow)
    {
        driver.close();
        driver.switchTo().window(originalWindow);
        System.out.println(driver.getTitle());
        String originalPage=ConfigReader.getProperty("urlLogout");
        driver.navigate().to(originalPage);
        logout.click();
        String expectTitle= ConfigReader.getProperty("expectedTitle");
        String actTitle= driver.getTitle();
        Assert.assertEquals(expectTitle,actTitle,"Title Mismatched");

    }
}
