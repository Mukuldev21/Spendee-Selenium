package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    //Locators
    @FindBy(xpath = "//span[contains(text(),' to Spendee')]")
    private WebElement logo;

    @FindBy(xpath="//input[@id='email']")
    private WebElement emailInput;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Method to verify that the login page is displayed
    public void verifyPageIsDisplayed() {
        // Verify that the login page is displayed by checking the presence of the logo
        wait.until(ExpectedConditions.visibilityOf(logo));
    }

    //Method to enter email input
    public void enterEmail(String email) {

        emailInput.sendKeys(email);
    }

    // Method to enter password input
    public void enterPassword(String password) {

        passwordInput.sendKeys(password);
    }

    public void clickLoginButton() {
        // Click the login button to submit the login form
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }







}
