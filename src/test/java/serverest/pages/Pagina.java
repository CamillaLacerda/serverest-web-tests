package serverest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import serverest.support.Espera;
import serverest.support.Navegador;

import java.net.URI;
import java.util.List;

/**
 * Ações comuns a todas as páginas. As páginas sabem onde ficam os elementos e
 * como usá-los; quem decide se o resultado está certo são os passos.
 */
public abstract class Pagina {

    protected final Navegador navegador;

    protected Pagina(Navegador navegador) {
        this.navegador = navegador;
    }

    /** Caminho da página aberta, como "/home". */
    public String caminho() {
        return URI.create(navegador.driver().getCurrentUrl()).getPath();
    }

    /** Avisos de sucesso e de erro, sem o "x" do botão de fechar. */
    public List<String> mensagens() {
        return textos(By.cssSelector(".alert > span, .alert > .alert-link"));
    }

    protected static By testId(String id) {
        return By.cssSelector("[data-testid='" + id + "']");
    }

    protected void clicar(By elemento) {
        espera().until(ExpectedConditions.elementToBeClickable(elemento)).click();
    }

    protected void digitar(By campo, String texto) {
        WebElement elemento = espera().until(ExpectedConditions.visibilityOfElementLocated(campo));
        elemento.clear();
        elemento.sendKeys(texto);
    }

    protected List<String> textos(By elementos) {
        return navegador.driver().findElements(elementos).stream().map(WebElement::getText).toList();
    }

    protected WebDriverWait espera() {
        return new WebDriverWait(navegador.driver(), Espera.LIMITE);
    }
}
