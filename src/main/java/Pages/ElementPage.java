package Pages;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static java.awt.SystemColor.text;

public class ElementPage  {
    WebDriver driver;
    public ElementPage(WebDriver driver){
this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath = "//span[text()='Text Box']")
    WebElement textBox;
    @FindBy(id = "userName")
    WebElement userName;
    @FindBy(id = "userEmail")
    WebElement email;
    @FindBy(id = "currentAddress")
    WebElement currentAddress;
    @FindBy(id = "permanentAddress")
    WebElement  permanentAddress;
    @FindBy(id = "submit")
    WebElement  submitButton;

    @FindBy(id="name")
    WebElement getNameValue;
    @FindBy(id="email")
    WebElement getEmailValue;
    @FindBy(xpath = "//p[@id='currentAddress']")
    WebElement getValueOfCurrentAddress;
    @FindBy(xpath = "//p[@id='permanentAddress']")
    WebElement geValueOfPermanentAddress;
    public  void clickOnTextBox() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(
                ExpectedConditions.visibilityOf(textBox)
        );
        textBox.click();
    }
public void enterValueInFullNameTextBox(String name)
{
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    wait.until(
            ExpectedConditions.visibilityOf(userName)
    );
    userName.sendKeys(name);
}
    public void enterValueInEmail(String emailId)
    {
        email.sendKeys(emailId);
    }
    public void enterValueInAddress(String address) {
        currentAddress.sendKeys(address);
    }
    public void enterValueInPermanentAddress(String permanentAddressValue) {
        permanentAddress.sendKeys(permanentAddressValue);
    }
    public void clickOnSubmitButton() {
        submitButton.click();
    }
    public String geValueOfName()
    {
        String name=getNameValue.getText();
        return name.split(":")[1];
    }
    public String geValueOfEmail()
    {
        String email=getEmailValue.getText();
        return email.split(":")[1];
    }
    public String getCurrentAddress()
    {
        String currentAddress=getValueOfCurrentAddress.getText();
        return currentAddress.split(":")[1];

    }

    public String getPermanentAddress()
    {
        String currentAddress=geValueOfPermanentAddress.getText();
        return currentAddress.split(":")[1];
    }
}
