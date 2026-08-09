package ui;

import PageObjects.MainPage;
import PageObjects.OrderPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class testOrderScooter extends testBrowser{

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

}
