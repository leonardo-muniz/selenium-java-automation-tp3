package br.com.leonardo.tp3;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.*;
import java.time.Duration;
import java.util.StringTokenizer;

public class LoginWithCookiesTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private final String URL = "https://demo.prestashop.com/#/en/front";
    private final File cookieFile = new File("cookies.data");

    @BeforeAll
    public static void setupClass() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    public void setupTest() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test
    public void testLoginWithCookies() throws IOException {
        driver.get(URL);

        // Entrar no iframe da loja
        switchToShopIframe();

        // Tenta carregar cookies se existir
        if (cookieFile.exists()) {
            loadCookiesAndRefresh(cookieFile);

            // Verifica se o login ainda é válido
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Sign out")));
                System.out.println("Login realizado via cookies.");
                return; // teste concluído
            } catch (TimeoutException ignored) {
                System.out.println("Cookies expirados, login manual necessário.");
            }
        }

        // Se não tiver cookies válidos, realiza login manual
        performLogin();

        // Salva cookies para próximas execuções
        saveCookies(cookieFile);
    }

    private void switchToShopIframe() {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
                By.cssSelector("iframe#framelive, iframe[name='framelive'], iframe")
        ));
    }

    private void performLogin() {
        // Clicar em "Sign in"
        WebElement loginLink = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign in")));
        loginLink.click();

        // Campo email (varia por tema)
        WebElement emailInput;
        try {
            emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
        } catch (TimeoutException e) {
            emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-email")));
        }

        // Campo senha (varia por tema)
        WebElement passwordInput;
        try {
            passwordInput = driver.findElement(By.id("passwd"));
        } catch (NoSuchElementException e) {
            passwordInput = driver.findElement(By.id("login-password"));
        }

        // Botão de login
        WebElement submitButton;
        try {
            submitButton = driver.findElement(By.id("SubmitLogin"));
        } catch (NoSuchElementException e) {
            submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
        }

        emailInput.sendKeys("aluno@infnet.edu.br"); // substitua pelo e-mail de teste
        passwordInput.sendKeys("senha123");          // substitua pela senha de teste
        submitButton.click();

        // Aguarda área logada aparecer
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Sign out")));
        System.out.println("Login manual realizado com sucesso.");
    }

    private void saveCookies(File file) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(file));
        for (Cookie cookie : driver.manage().getCookies()) {
            writer.write(
                    cookie.getName() + ";" +
                            cookie.getValue() + ";" +
                            cookie.getDomain() + ";" +
                            cookie.getPath() + ";" +
                            cookie.getExpiry() + ";" +
                            cookie.isSecure()
            );
            writer.newLine();
        }
        writer.close();
        System.out.println("Cookies salvos em " + file.getAbsolutePath());
    }

    private void loadCookiesAndRefresh(File file) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;
        while ((line = reader.readLine()) != null) {
            StringTokenizer tokenizer = new StringTokenizer(line, ";");
            String name = tokenizer.nextToken();
            String value = tokenizer.nextToken();
            String domain = tokenizer.nextToken();
            String path = tokenizer.nextToken();
            String expiry = tokenizer.nextToken();
            boolean isSecure = Boolean.parseBoolean(tokenizer.nextToken());

            Cookie.Builder builder = new Cookie.Builder(name, value)
                    .domain(domain)
                    .path(path)
                    .isSecure(isSecure);
            driver.manage().addCookie(builder.build());
        }
        reader.close();

        driver.navigate().refresh();
        switchToShopIframe(); // necessário após refresh
        System.out.println("Cookies carregados e página atualizada.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
