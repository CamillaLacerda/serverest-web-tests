package serverest.support;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/** Um Chrome por cenário, aberto só quando o primeiro passo precisa dele. */
public class Navegador {

    private static final String FRONT_URL = System.getProperty("front.url", "http://localhost:8080");
    private static final boolean SEM_JANELA = Boolean.parseBoolean(System.getProperty("headless", "true"));

    private WebDriver driver;

    public WebDriver driver() {
        if (driver == null) {
            driver = abrirChrome();
        }
        return driver;
    }

    public void abrir(String caminho) {
        driver().get(FRONT_URL + caminho);
    }

    /** O front guarda a sessão no localStorage do navegador. */
    public void guardarNoLocalStorage(String chave, String valor) {
        ((JavascriptExecutor) driver()).executeScript("localStorage.setItem(arguments[0], arguments[1])", chave, valor);
    }

    public boolean estaAberto() {
        return driver != null;
    }

    public byte[] capturarTela() {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    public void fechar() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    private static WebDriver abrirChrome() {
        ChromeOptions opcoes = new ChromeOptions();
        opcoes.addArguments("--window-size=1366,900");
        if (SEM_JANELA) {
            opcoes.addArguments("--headless=new");
        }
        return new ChromeDriver(opcoes);
    }
}
