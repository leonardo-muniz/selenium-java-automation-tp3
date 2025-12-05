package br.com.leonardo.tp3;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeAll
    public static void setupClass() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    public void setupTest() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void captureScreenshots() throws IOException {
        // 1. Acessa a página de teste
        driver.get("https://demo.prestashop.com/#/en/front");

        // 2. Entrar no iFrame principal da loja
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
                By.cssSelector("iframe#framelive, iframe[name='framelive'], iframe")
        ));

        // 3. Exemplo: Captura screenshot da página inteira
        captureFullPageScreenshot("full_page");

        // 4. Exemplo: Captura screenshot de um elemento específico (ex: "Contact us" link)
        WebElement contactLink = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Contact us")));
        captureElementScreenshot(contactLink, "contact_us_link");
    }

    /**
     * Captura screenshot da página inteira
     */
    private void captureFullPageScreenshot(String namePrefix) throws IOException {
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        saveScreenshotFile(screenshot, namePrefix);
    }

    /**
     * Captura screenshot de um elemento específico
     */
    private void captureElementScreenshot(WebElement element, String namePrefix) throws IOException {
        File screenshot = element.getScreenshotAs(OutputType.FILE);
        saveScreenshotFile(screenshot, namePrefix);
    }

    /**
     * Salva screenshot no sistema de arquivos
     */
    private void saveScreenshotFile(File screenshot, String namePrefix) throws IOException {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        Path destination = Path.of(System.getProperty("user.dir"), "screenshots", namePrefix + "_" + timestamp + ".png");
        Files.createDirectories(destination.getParent());
        Files.copy(screenshot.toPath(), destination, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Screenshot salva em: " + destination);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
