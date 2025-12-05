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

public class ShoppingCartTest {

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
        // Configura espera explícita de até 10 segundos
        wait = new WebDriverWait(driver, Duration.ofSeconds(16));
    }

    @Test
    public void testAddProductToCartWithScroll() throws InterruptedException {
        // 1. Navegar para a loja
        driver.get("https://demo.prestashop.com/#/en/front");

        // Aguarda o carregamento do iFrame da demo (se necessário) ou foca no conteúdo principal
        driver.switchTo().frame("framelive");

        // 2. Localizar um produto específico (ex: "Hummingbird Printed T-Shirt")
        // O produto pode estar abaixo da dobra da página
        WebElement productContainer = driver.findElement(By.xpath("//article[contains(., 'Hummingbird Printed T-Shirt')]"));

        // 3. Implementação de Scroll Automático (JavascriptExecutor)
        // Necessário para garantir que o elemento esteja visível antes da interação
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments.scrollIntoView(true);", productContainer);
        Thread.sleep(1000); // Pausa breve para estabilização visual após o scroll

        // 4. Clicar no produto para abrir os detalhes (ou adicionar diretamente se houver botão rápido)
        productContainer.click();

        // 5. Adicionar ao carrinho
        WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(By.className("add-to-cart")));
        addToCartBtn.click();

        // 6. Validar a adição e a quantidade
        // Aguarda o Modal de confirmação aparecer
        WebElement modalTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("myModalLabel")));

        // Validação 1: Título do modal de sucesso
        String successMessage = modalTitle.getText();
        Assertions.assertTrue(successMessage.contains("Product successfully added"), "A mensagem de sucesso não foi exibida.");

        // Validação 2: Verificar quantidade no carrinho (dentro do modal)
        WebElement quantityElement = driver.findElement(By.cssSelector(".cart-content .cart-products-count"));
        String quantityText = quantityElement.getText();

        // O texto geralmente é "There is 1 item in your cart."
        Assertions.assertTrue(quantityText.contains("1 item"), "A quantidade no carrinho está incorreta. Esperado: 1 item.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
