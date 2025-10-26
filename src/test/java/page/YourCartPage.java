package page;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.*;

import static com.codeborne.selenide.Selenide.*;

public class YourCartPage {

    private SelenideElement checkoutButton = $x("//button[@data-test='checkout']");


    public BuyInformationPage clickCheckoutButton() {

        try {
            checkoutButton.click();
        } catch (ElementNotInteractableException e) {

            try {
                Selenide.switchTo().alert().dismiss();
            } catch (NoAlertPresentException ex) {

                executeJavaScript("arguments[0].click();", checkoutButton);
            }

            checkoutButton.click();
        }
        return new BuyInformationPage();
    }
}