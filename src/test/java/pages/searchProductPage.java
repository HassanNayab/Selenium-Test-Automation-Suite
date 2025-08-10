package pages;

import config.ConfigReader;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.Set;

public class searchProductPage {
    WebDriver driver;
    Actions actions;


    @FindBy(xpath="//input[@placeholder='Search for products...']")
    WebElement searchProduct;

    @FindBy(xpath="//img[src='https://punjabistore.com.pk/wp-content/uploads/2022/02/Daal-Chana-346x310.jpg']")
    WebElement productFound;


    public searchProductPage(WebDriver driver, Actions actions)
    {
        this.driver=driver;
        this.actions=actions;
        PageFactory.initElements(driver,this);
    }

    public void enterProduct(String inputProduct)
    {
        actions.sendKeys(searchProduct,inputProduct).sendKeys(Keys.ENTER).build().perform();
    }

    public void verifyProduct()
    {
         int time=Integer.parseInt(ConfigReader.getProperty("time"));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
        wait.until(ExpectedConditions.visibilityOf(productFound));
        Assert.assertTrue(productFound.isDisplayed(), "Product not found");
    }
    public void clickProduct()
    {
        productFound.click();
    }
    public void newWindow(String originalWindow)
    {
        driver.switchTo().newWindow(WindowType.TAB);
        String newWindowPage=ConfigReader.getProperty("urlNewWindow");
        driver.navigate().to(newWindowPage);

        Set<String> allWindowHandles = driver.getWindowHandles();
        for (String windowHandle : allWindowHandles) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        System.out.println("New Tab Window: "+driver.getTitle());

    }
}
