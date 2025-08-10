package base;

import config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;


public class baseTest {

    protected WebDriver driver;
    protected Actions actions;

    @BeforeClass
    public void setup() {
        String driverName= ConfigReader.getProperty("driverName");
        String path=ConfigReader.getProperty("path");
        System.setProperty(driverName, path);
        driver = new ChromeDriver();
        actions = new Actions(driver);
        driver.manage().window().maximize();
        String url=ConfigReader.getProperty("url");
        driver.get(url);
    }


    @AfterClass
    public void tearDown()
        {
            if(driver!=null)
            {
                driver.quit();
            }
        }

    }

