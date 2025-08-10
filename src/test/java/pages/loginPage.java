package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import static org.openqa.selenium.By.linkText;

public class loginPage {

    WebDriver driver;
    Actions actions;

    @FindBy(id="username")
    WebElement emailField;

    @FindBy(xpath="//button[@value='Log in']")
    WebElement loginButton;

    @FindBy(linkText="DASHBOARD")
    WebElement dashboard;

    @FindBy(xpath="//input[@placeholder='Search for products...']")
    WebElement searchProduct;

    @FindBy(xpath="//a[text()='Daal Chana']")
    WebElement productFound;


    public loginPage(WebDriver driver, Actions actions)
    {
        this.driver=driver;
        this.actions=actions;
        PageFactory.initElements(driver,this);
    }

    public void login(String email, String password)
     {
         actions.sendKeys(emailField, email).sendKeys(Keys.TAB).sendKeys(password).build().perform();
     }
     public void loginBtnClick()
        {
        actions.moveToElement(loginButton).click().perform();
        }
      public void verify()
      {
          Assert.assertTrue(dashboard.isDisplayed(),"Dashboard not found");
      }

      public void enterProduct(String inputProduct)
      {
          actions.sendKeys(searchProduct,inputProduct).sendKeys(Keys.ENTER).build().perform();
      }

    public void verifyProduct()
    {
        Assert.assertTrue(productFound.isDisplayed(), "Product not found");
    }
}
