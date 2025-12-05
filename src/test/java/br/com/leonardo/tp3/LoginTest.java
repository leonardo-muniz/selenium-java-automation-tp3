package br.com.leonardo.tp3;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {

    private WebDriver driver;
    private WebDriverWait espera;

    @BeforeEach
    public void configurar() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        espera = new WebDriverWait(driver, Duration.ofSeconds(12));
        driver.manage().window().maximize();
    }

    @Test
    public void deveRealizarLoginComSucesso() {
        // 1. Acessar a página de login
        driver.get("https://practicetestautomation.com/practice-test-login/");

        // 2. Localizar e preencher o campo de usuário
        WebElement campoUsuario = driver.findElement(By.id("username"));
        campoUsuario.sendKeys("student");

        // 3. Localizar e preencher o campo de senha
        WebElement campoSenha = driver.findElement(By.id("password"));
        campoSenha.sendKeys("Password123");

        // 4. Clicar no botão de Submit
        WebElement botaoEnviar = driver.findElement(By.id("submit"));
        botaoEnviar.click();

        // 5. Validar se o login ocorreu (Verificação de URL)
        // Aguarda a URL mudar para a página de sucesso
        espera.until(ExpectedConditions.urlContains("logged-in-successfully"));

        String urlAtual = driver.getCurrentUrl();
        System.out.println("URL atual: " + urlAtual);

        // Validação via JUnit
        assertTrue(urlAtual.contains("logged-in-successfully"), "A URL deveria conter a confirmação de sucesso.");

        // 6. Validação extra: Verificar se o botão de Logout apareceu
        WebElement botaoLogout = espera.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Log out")));
        assertTrue(botaoLogout.isDisplayed(), "O botão de Logout deve estar visível.");

        // Adiciona uma pausa de 2 segundos (2000 milissegundos) antes de fechar
        // ISSO VAI ADICIONAR A PAUSA DE 2 SEGUNDOS
        try {
            System.out.println("Pausando por 2 segundos para visualizar o resultado...");
            Thread.sleep(2000); // 2000 milissegundos = 2 segundos
        } catch (InterruptedException e) {
            // Em testes, geralmente não fazemos nada aqui, a menos que a interrupção seja crítica.
            Thread.currentThread().interrupt(); // Restaura o status de interrupção
        }
    } // A execução do teste termina aqui, e @AfterEach será chamado.

    @AfterEach
    public void finalizar() {
        if (driver != null) {
            System.out.println("Fechando o navegador...");
            driver.quit();
        }
    }
}
