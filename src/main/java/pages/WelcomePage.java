package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class WelcomePage extends BasePage {


    //Locators
    @FindBy(css = ".header__logo")
    public WebElement logo;

    @FindBy(xpath = "//li[@class='link-hr']//a[text()='Login']")
    public WebElement loginLinkLocator;

    // Constructor for WelcomePage that initializes the WebDriver and waits
    public WelcomePage(WebDriver driver) {
        super(driver);
    }

    public void verifyPageIsDisplayed() {
        // Verify that the welcome page is displayed by checking the presence of the logo
        wait.until(driver -> logo.isDisplayed());
    }
    public void clickLoginLink() {
        // Click the login link to navigate to the login page
        //wait.until(driver -> loginLinkLocator.isDisplayed());
        loginLinkLocator.click();
    }

    // Add methods specific to the Welcome Page here
    // For example, methods to interact with elements on the welcome page
}
