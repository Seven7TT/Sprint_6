package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Поле "Имя"
    private By fieldFirstName = By.xpath("//input[contains(@placeholder, 'Имя')]");

    // Поле "Фамилия"
    private By fieldLastName = By.xpath("//input[contains(@placeholder, 'Фамилия')]");

    // Поле "Адрес"
    private By fieldAddress = By.xpath("//input[contains(@placeholder, '* Адрес: куда привезти заказ')]");

    // Поле "Станция метро"
    private By fieldMetroStation = By.xpath("//input[contains(@placeholder, '* Станция метро')]");

    // Поле "Телефон"
    private By fieldPhoneNumber = By.xpath("//input[contains(@placeholder, '* Телефон: на него позвонит курьер')]");

    // Кнопка "Далее"
    private By nextButton = By.xpath(".//button[contains(text(), 'Далее')]");

    // Поле "Когда привезти самокат"
    private By rentalDate = By.xpath("//input[@placeholder='* Когда привезти самокат']");

    // Поле "Срок аренды"
    private By rentalPeriod = By.className("Dropdown-root");

    // Срок аренды

    // Сутки
    private By rentalPeriodOneDay = By.xpath("//div[@class='Dropdown-menu']//div[text()='сутки']");

    // Двое суток
    private By rentalPeriodTwoDays = By.xpath("//div[@class='Dropdown-menu']//div[text()='двое суток']");

    // Трое суток
    private By rentalPeriodThreeDays = By.xpath("//div[@class='Dropdown-menu']//div[text()='трое суток']");

    // Четверо суток
    private By rentalPeriodFourDays = By.xpath("//div[@class='Dropdown-menu']//div[text()='четверо суток']");

    // Пять суток
    private By rentalPeriodFiveDays = By.xpath("//div[@class='Dropdown-menu']//div[text()='пятеро суток']");

    // Шесть суток
    private By rentalPeriodSixDays = By.xpath("//div[@class='Dropdown-menu']//div[text()='шестеро суток']");

    // Семь суток
    private By rentalPeriodSevenDays = By.xpath("//div[@class='Dropdown-menu']//div[text()='семеро суток']");

    // Поле "Цвет самоката", checkbox "черный жемчуг", "серая безысходность"
    private By colorBlack = By.id("black");

    private By colorGrey = By.id("grey");

    // Поле "Комментарий для курьера"
    private By commentField = By.xpath("//input[contains(@placeholder, 'Комментарий для курьера')]");

    // Кнопка "Заказать"
    private By orderButton = By.xpath(".//button[(@class ='Button_Button__ra12g Button_Middle__1CSJM' and text()='Заказать')]");

    // Кнопка "Да", подтверждения заказа
    private By confirmButton = By.xpath("//button[contains(@class, 'Button_Button__ra12g') and contains(., 'Да')]");

    // Сообщение об успешном создании заказа
    private By successMessage = By.xpath("//div[contains(@class, 'Order_ModalHeader') and contains(text(), 'Заказ')]");


    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    // Методы

    // Ввод "Имя"
    public OrderPage setFirstName(String firstName) {
        driver.findElement(fieldFirstName).sendKeys(firstName);
        return this;
    }

    // Ввод "Фамилия"
    public OrderPage setLastName(String lastName) {
        driver.findElement(fieldLastName).sendKeys(lastName);
        return this;
    }
    // Ввод "Адрес"
    public OrderPage setAddress(String address) {
        driver.findElement(fieldAddress).sendKeys(address);
        return this;
    }
    // Выбор "метро"
    public OrderPage selectMetroStation(String metroStation) {
        driver.findElement(fieldMetroStation).click();
        driver.findElement(fieldMetroStation).sendKeys(metroStation);
        By metroOption = By.xpath("//div[contains(@class, 'Order_Text__') and text()='" + metroStation + "']");
        driver.findElement(metroOption).click();

        return this;
    }
    // Ввод "телефон"
    public OrderPage setPhoneNumber(String phoneNumber) {
        driver.findElement(fieldPhoneNumber).sendKeys(phoneNumber);
        return this;
    }
    // Кликнуть "Далее"
    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    // Ввод "Дата"
    public OrderPage sendRentalDate(String date) {
        driver.findElement(rentalDate).sendKeys(date);
        driver.findElement(rentalDate).sendKeys(Keys.ENTER);
        return this;
    }

    // Ввод "Срок аренды"
    public OrderPage selectRentalPeriod(String periodKey) {
        driver.findElement(rentalPeriod).click();

        By periodOption;
        switch (periodKey) {
            case "oneDay":
                periodOption = rentalPeriodOneDay;
                break;
            case "twoDays":
                periodOption = rentalPeriodTwoDays;
                break;
            case "threeDays":
                periodOption = rentalPeriodThreeDays;
                break;
            case "fourDays":
                periodOption = rentalPeriodFourDays;
                break;
            case "fiveDays":
                periodOption = rentalPeriodFiveDays;
                break;
            case "sixDays":
                periodOption = rentalPeriodSixDays;
                break;
            case "sevenDays":
                periodOption = rentalPeriodSevenDays;
                break;
            default:
                periodOption = rentalPeriodOneDay;
        }
        driver.findElement(periodOption).click();
        return this;
    }

    // Выбор "цвета самоката"
    public OrderPage selectColor(String color) {
        if (color.equals("black")) {
            driver.findElement(colorBlack).click();
        } else if (color.equals("grey")) {
            driver.findElement(colorGrey).click();
        }
        return this;
    }

    // Ввод "Комментарий для курьера"
    public OrderPage sendComment(String inputComment) {
        driver.findElement(commentField).sendKeys(inputComment);
        return this;
    }

    // Кликнуть "Заказать"
    public OrderPage clickOrderButton() {
        driver.findElement(orderButton).click();
        return this;
    }

    // Кликнуть "Да", подтверждения заказа
    public OrderPage clickConfirmButtonYes() {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        driver.findElement(confirmButton).click();
        return this;
    }


    public boolean isModalOrderWindowDisplayed() {
        return driver.findElement(successMessage).isDisplayed();
    }
}
