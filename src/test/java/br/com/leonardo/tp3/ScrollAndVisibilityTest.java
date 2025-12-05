package br.com.leonardo.tp3;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

public class ScrollAndVisibilityTest {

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
        wait = new WebDriverWait(driver, Duration.ofSeconds(16));
    }

    @Test
    public void testScrollDownAndUp() throws InterruptedException {
        // 1. Navegação para a Home
        driver.get("https://demo.prestashop.com/#/en/front");

        // Aguarda carregamento do iFrame da demo se necessário, ou foca no conteúdo
        // driver.switchTo().frame("framelive"); // Descomentar se o site carregar dentro de iframe

        // 2. Verificar estado inicial (Topo visível)
        WebElement logo = driver.findElement(By.cssSelector("#_desktop_logo a"));
        Assertions.assertTrue(logo.isDisplayed(), "O logo deveria estar visível no topo.");

        // 3. Executar Scroll Down até o final da página
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

        // Pausa para simular o tempo de rolagem e renderização
        Thread.sleep(2000);

        // 4. Validar que chegamos ao rodapé (Elemento 'Newsletter' ou 'Store Information')
        // Localiza o bloco de newsletter ou links do rodapé
        WebElement footerElement = driver.findElement(By.id("footer"));

        // Utilizamos ExpectedConditions para garantir que está visível antes de asserção
        wait.until(ExpectedConditions.visibilityOf(footerElement));
        Assertions.assertTrue(footerElement.isDisplayed(), "O rodapé deveria estar visível após o scroll down.");

        // 5. Executar Scroll Up de volta ao topo
        js.executeScript("window.scrollTo(0, 0);");
        Thread.sleep(2000);

        // 6. Validar que voltamos ao topo
        // Verifica se o logo está visível e na viewport (embora isDisplayed verifique visibilidade,
        // o JS scroll garante a posição).
        Assertions.assertTrue(logo.isDisplayed(), "O logo deve estar visível novamente após subir.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
