package br.com.leonardo.tp3;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class ContactFormTest {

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
    public void testContactUsPrestaShop() throws InterruptedException {

        driver.get("https://demo.prestashop.com/#/en/front");

        // === 1. Entrar no iFrame principal da loja ===
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
                By.cssSelector("iframe#framelive, iframe[name='framelive'], iframe")
        ));

        // === 2. clicar no Contact Us ===
        WebElement contactLink = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText("Contact us")
                )
        );
        contactLink.click();

        // === 3. Preencher SELECT de assunto ===
        WebElement subjectHeading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("id_contact"))
        );
        new Select(subjectHeading).selectByIndex(1);

        // === 4. Preencher email ===
        WebElement emailInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("email"))
        );
        emailInput.sendKeys("aluno@infnet.edu.br");

        // === 5. Preencher MESSAGE (campo varia entre temas) ===
        WebElement messageInput;

        try {
            // Tema Classic: #message
            messageInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));
        } catch (TimeoutException e1) {
            try {
                // Tema Modern: textarea[name='message']
                messageInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("textarea[name='message']")
                ));
            } catch (TimeoutException e2) {
                throw new RuntimeException("Campo MESSAGE não encontrado em nenhum tema!");
            }
        }

        messageInput.sendKeys("Teste automatizado TP3 - Engenharia de Testes.");

        // === 6. Checkbox GDPR (quando existe) ===
        try {
            WebElement gdprCheckbox = driver.findElement(By.cssSelector("input[type='checkbox']"));
            if (!gdprCheckbox.isSelected()) {
                gdprCheckbox.click();
            }
        } catch (Exception ignored) {}

        // === 7. Botão de enviar (varia entre temas) ===
        WebElement submitButton;

        try {
            // Tema Classic
            submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.name("submitMessage")));
        } catch (TimeoutException e1) {
            try {
                // Tema Modern
                submitButton = wait.until(ExpectedConditions.elementToBeClickable(
                        By.cssSelector("button[type='submit']")
                ));
            } catch (TimeoutException e2) {
                throw new RuntimeException("Botão de envio não encontrado!");
            }
        }

        submitButton.click();

        // Ver resultado por 3s
        Thread.sleep(3000);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
