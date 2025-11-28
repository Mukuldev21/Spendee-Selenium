package tests;


import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    //public WelcomePage welcomePage;
    public LoginPage loginPage;
    private String email;
    private String password;

    @BeforeSuite(dependsOnMethods = "loadConfigFiles")
    public void initCredentials() {
        // Initialize valid credentials from the JSON file

         email = validCredentials.get("email").getAsString();
         password = validCredentials.get("password").getAsString();
    }

    @Test(priority = 1, description = "Verify user is on the Welcome Page ")
    public void verifyUserIsOnWelcomePage() throws InterruptedException {

        loginPage = new LoginPage(driver);
        loginPage.verifyPageIsDisplayed();
        System.out.println("User is on the Welcome Page");
        Thread.sleep(2000);
        String currentUrl = driver.getCurrentUrl();
        //Assert.assertTrue(currentUrl.contains("https://app.spendee.com/dashboard"),"User is not on the expected URL after login: " + currentUrl);
        System.out.println("Current URL: " + currentUrl);
    }

    @Test(priority = 2, description = "Verify user can login with valid credentials")
    public void loginWithValidCredentials() {
        // Assuming you have a method to get valid credentials from your config or JSON file

        initCredentials();
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
    }
}
