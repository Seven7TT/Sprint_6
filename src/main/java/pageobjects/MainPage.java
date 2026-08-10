package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.Duration;

public class MainPage {
    private WebDriver driver;


    //локатор "да все привыкли"
    private By cookieButton = By.id("rcc-confirm-button");
    // локатор, кнопка "Заказать" вверху страницы
    private By upOrderButton = By.className("Button_Button__ra12g");
    // локатор, кнопка "Заказать" в середине страницы
    private By middleOrderButton = By.className("Button_Button__ra12g");

    public MainPage openSite() {
        driver.get("https://qa-scooter.education-services.ru/");
        return this;
    }

    // локатор "Вопросы о важном"
    private static final String[] questionsArray = new String[]{
            "accordion__heading-0",
            "accordion__heading-1",
            "accordion__heading-2",
            "accordion__heading-3",
            "accordion__heading-4",
            "accordion__heading-5",
            "accordion__heading-6",
            "accordion__heading-7"
    };
    private static final String[] answersArray = new String[]{
            "accordion__panel-0",
            "accordion__panel-1",
            "accordion__panel-2",
            "accordion__panel-3",
            "accordion__panel-4",
            "accordion__panel-5",
            "accordion__panel-6",
            "accordion__panel-7"
    };

    //конструктор
    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    // Методы
    // Кликнуть по "да все привыкли"
    public MainPage clickCookieButton() {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(cookieButton)).click();
        return this;
    }

    // Кликнуть по: кнопка "Заказать" вверху страницы
    public MainPage clickUpOrderButton() {
        driver.findElement(upOrderButton).click();
        return this;
    }

    // Кликнуть по: кнопка "Заказать" в середине страницы
    public MainPage clickMiddleOrderButton() {
        driver.findElement(middleOrderButton).click();
        return this;
    }

    // Перейти к "Вопросы о важном"
    public MainPage scrollToFirstQuestions() {
        WebElement lastQuestionArrow = driver.findElement(By.id(questionsArray[7]));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", lastQuestionArrow);
        return this;
    }

    public MainPage clickQuestionButton(int index) {
        driver.findElement(By.id(questionsArray[index])).click();
        return this;
    }

    public MainPage checkTextInOpenPanel(String expectedText, int answerNumber) {
        By answerLocator = By.id(answersArray[answerNumber]);
        WebElement answerPanel = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(answerLocator));
        assertEquals(expectedText, answerPanel.getText());
        return this;
    }
    }
