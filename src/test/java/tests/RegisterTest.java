package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.openqa.selenium.JavascriptExecutor;
public class RegisterTest extends BaseTest {

    @Test
    public void registerUser()  throws InterruptedException {

        //System.out.println("Test is running");

        driver.get(TestData.BASE_URL);

        waitForElement(By.cssSelector("[data-test-id='homeHeader-openSignUp']")).click();

        waitForElement(By.id("fullName"))
                .sendKeys(TestData.NAME);

        waitForElement(By.id("email"))
                .sendKeys(TestData.EMAIL);

        waitForElement(By.id("cellPhone"))
                .sendKeys(TestData.PHONE);

        //System.out.println(driver.getPageSource().contains("agreeToTerms"));

        WebElement checkbox = driver.findElement(By.id("agreeToTerms"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", checkbox);

        waitForElement(
                By.xpath("//button[@type='submit']")
        ).click();

    }
}