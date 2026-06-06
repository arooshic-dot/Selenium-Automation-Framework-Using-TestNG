package StepDefinition;

import Base.BaseTest;

import Base.BaseTest;
import Pages.ElementPage;
import io.cucumber.java.en.*;
import Pages.LoginPages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class LoginStep extends BaseTest {
    LoginPages login;
    ElementPage elementPage;
    @Given("User launches browser")
    public void launchBrowser() {
        setup();
    }

    @When("User opens application")
    public void openApp() {
        driver.get("https://demoqa.com/login");
        driver.manage().window().maximize();

    }

    @And("User enters valid credentials")
    public void enterData() throws InterruptedException {
        login = new LoginPages(driver);
        Thread.sleep(20000);
        login.login("Admin","admin123");
    }

    @Then("User should login successfully")
    public void verifyLogin() {
        System.out.println("Login Success");
        closeBrowser();
    }
    @When("select the element Label")
    public void select_the_element_label() {
        String expectedName = "name";
        String expectedEmail = "email@gmail.com";
        String expectedCurrentAddress = "address";
        String expectedPermanentAddress = "Permanent Address";
        if(elementPage == null) {
            elementPage = new ElementPage(driver);
        }
        elementPage = new ElementPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
       WebElement element=wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='header-text']//*[name()='svg'])[1]"))
        );
        element.click();
        elementPage.clickOnTextBox();
        elementPage.enterValueInFullNameTextBox(expectedName);
        elementPage.enterValueInEmail(expectedEmail);
        elementPage.enterValueInAddress(expectedCurrentAddress);
        elementPage.enterValueInPermanentAddress(expectedPermanentAddress);
        elementPage.clickOnSubmitButton();
        String actualName=elementPage.geValueOfName();
        String actualEmail=elementPage.geValueOfEmail();
        String actualCurrentAddress=elementPage.getCurrentAddress();
        String actualPermanentAddress=elementPage.getPermanentAddress();

        Assert.assertEquals(actualEmail, expectedEmail);
        Assert.assertEquals(actualCurrentAddress, expectedCurrentAddress);
        Assert.assertEquals(actualPermanentAddress, expectedPermanentAddress);
    }
    @Then("close the browser")
    public void close_the_browser() {
        driver.close();
        closeBrowser();
    }
}
