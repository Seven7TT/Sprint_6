package ui;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pageobjects.MainPage;
import pageobjects.OrderPage;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestOrderScooter extends TestBrowser {

    @Test
    public void clickUpOrderButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        MainPage mainPage = new MainPage(driver);
        mainPage.clickCookieButton();
        mainPage.clickUpOrderButton();

        OrderPage orderPage = new OrderPage(driver);
        orderPage.setFirstName("Павел")
                .setLastName("Павлов")
                .setAddress("ул. Печали д. 13")
                .selectMetroStation("Лубянка")
                .setPhoneNumber("89001112233")
                .clickNextButton();

        orderPage.sendRentalDate("09.08.2026")
                .selectRentalPeriod("oneDay")
                .selectColor("black")
                .sendComment("По возможности, срочно")
                .clickOrderButton()
                .clickConfirmButtonYes();

        boolean isDisplayed = orderPage.isModalOrderWindowDisplayed();
        assertTrue(isDisplayed, "Заказ был оформлен успешно");
    }

    @Test
    public void clickMiddleOrderButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        MainPage mainPage = new MainPage(driver);
        mainPage.clickCookieButton();
        mainPage.clickMiddleOrderButton();

        OrderPage orderPage = new OrderPage(driver);
        orderPage.setFirstName("Павел")
                .setLastName("Павлов")
                .setAddress("ул. Печали д. 13")
                .selectMetroStation("Лубянка")
                .setPhoneNumber("89001112233")
                .clickNextButton();

        orderPage.sendRentalDate("09.08.2026")
                .selectRentalPeriod("oneDay")
                .selectColor("black")
                .sendComment("По возможности, срочно")
                .clickOrderButton()
                .clickConfirmButtonYes();

        boolean isDisplayed = orderPage.isModalOrderWindowDisplayed();
        assertTrue(isDisplayed, "Заказ был оформлен успешно");
    }


    @ParameterizedTest
    @CsvSource({
            "Павел, Павлов, ул. Печали д. 13, Лубянка, 89001112233, 09.08.2026, oneDay, black, По возможности, срочно",
            "Анна, Иванова, ул. Ленина д. 5, Комсомольская, 89002223344, 10.08.2026, twoDays, grey, Жду курьера",
            "Иван, Петров, пр. Мира д. 10, Сокольники, 89003334455, 11.08.2026, threeDays, black, Позвонить перед приездом"
    })
    public void orderScooterTest(String firstName, String lastName, String address,
                                 String metroStation, String phoneNumber, String rentalDate,
                                 String rentalPeriod, String color, String comment) {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickCookieButton();
        mainPage.clickUpOrderButton();

        OrderPage orderPage = new OrderPage(driver);
        orderPage.setFirstName(firstName)
                .setLastName(lastName)
                .setAddress(address)
                .selectMetroStation(metroStation)
                .setPhoneNumber(phoneNumber)
                .clickNextButton();

        orderPage.sendRentalDate(rentalDate)
                .selectRentalPeriod(rentalPeriod)
                .selectColor(color)
                .sendComment(comment)
                .clickOrderButton()
                .clickConfirmButtonYes();

        boolean isDisplayed = orderPage.isModalOrderWindowDisplayed();
        assertTrue(isDisplayed, "Заказ для " + firstName + " " + lastName + " был оформлен успешно");
    }
}
