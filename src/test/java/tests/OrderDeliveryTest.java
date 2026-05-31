package tests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import java.util.List;

public class OrderDeliveryTest extends BaseTest {

    @Test
    public void orderDeliveryTest() throws InterruptedException {

        driver.get(TestData.BASE_URL);

        waitForElement(By.id("homePage_SelectAddress"))
                .sendKeys("תרשיש 10 אופקים");

        List<WebElement> options = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.cssSelector("#homePage_DropDownAddress li:not(#CURRENT_LOCATION)")
                )
        );

        options.get(0).click();

        waitForClickable(
                By.cssSelector("[data-test-id='cuisineItem']")
        ).click();

        waitForClickable(
                By.xpath("//a[.//div[contains(text(),'בורגרים אופקים')]]")
        ).click();

        List<WebElement> dishes = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.cssSelector("[data-test-id^='dish_id_']")
                )
        );

        if (dishes.size() < 3) {
            throw new AssertionError("נמצאו פחות מ-3 מוצרים במסעדה");
        }

        for (int i = 0; i < 3; i++) {

            dishes = driver.findElements(
                    By.cssSelector("[data-test-id^='dish_id_']")
            );

            wait.until(
                    ExpectedConditions.elementToBeClickable(
                            dishes.get(i)
                    )
            ).click();

            waitForClickable(
                    By.xpath("//button[contains(.,'הוספת מנה')]")
            ).click();

            waitForDisappear(
                    By.xpath("//button[contains(.,'הוספת מנה')]")
            );
        }

        waitForClickable(
                By.cssSelector("[data-test-id='proceedToCheckoutBtn']")
        ).click();

        waitForElement(By.id("email"))
                .sendKeys(TestData.EMAIL);
        waitForElement(
                By.xpath("//button[@type='submit']")
        ).click();
    }
}