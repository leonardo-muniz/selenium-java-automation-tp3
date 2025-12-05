package br.com.leonardo.tp3;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

public class Exercicio3LojaTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void configurar() {
        // Configura o driver do Chrome
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        // Define uma espera explícita de até 10 segundos para elementos lentos
        wait = new WebDriverWait(driver, Duration.ofSeconds(16));

        driver.manage().window().maximize();
        driver.get("https://demo.prestashop.com/#/en/front");

        // O site roda dentro de um iframe, é obrigatório trocar o foco para ele
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("framelive"));
    }

    @Test
    public void automatizarFormularioDeContato() {
        System.out.println("Iniciando teste: Contact Us Form");

        // Localiza e clica no link de contato
        WebElement linkContato = wait.until(ExpectedConditions.elementToBeClickable(By.id("contact-link")));
        linkContato.click();

        // Aguarda o formulário carregar
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("contact-form")));

        // Preenche o Assunto usando a classe Select para lidar com o dropdown
        Select seletorAssunto = new Select(driver.findElement(By.name("id_contact")));
        seletorAssunto.selectByIndex(1); // Seleciona Webmaster ou Customer Service

        // Preenche E-mail e Mensagem
        driver.findElement(By.id("email")).sendKeys("aluno.teste@email.com");
        driver.findElement(By.id("contactform-message")).sendKeys("Exercício 3 do TP3 realizado com sucesso.");

        // Clica no botão de enviar
        driver.findElement(By.name("submitMessage")).click();

        // Valida se a mensagem de sucesso apareceu
        WebElement alerta = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert-success")));
        if (alerta.getText().contains("Your message has been successfully sent")) {
            System.out.println("Sucesso: Mensagem enviada.");
        }
    }

    @Test
    public void automatizarAdicaoAoCarrinho() {
        System.out.println("Iniciando teste: Add Products in Cart");

        // Clica em um produto na vitrine (primeiro produto visível)
        WebElement produto = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".product-description a")));
        produto.click();

        // Na página do produto, clica no botão adicionar ao carrinho
        WebElement botaoAdicionar = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.add-to-cart")));
        botaoAdicionar.click();

        // Aguarda o pop-up (modal) de confirmação aparecer
        WebElement modalConfirmacao = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("blockcart-modal")));

        // Verifica o texto de sucesso no modal
        if (modalConfirmacao.getText().contains("Product successfully added")) {
            System.out.println("Sucesso: Produto adicionado ao carrinho.");
        }

        // Clica no botão de finalizar compra dentro do modal
        WebElement botaoCheckout = modalConfirmacao.findElement(By.cssSelector("a.btn-primary"));
        botaoCheckout.click();
    }

    @AfterEach
    public void finalizar() {
        if (driver != null) {
            driver.quit();
        }
    }
}
