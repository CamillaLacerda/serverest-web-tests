package serverest.pages;

import org.openqa.selenium.By;
import serverest.support.Navegador;

import java.util.List;

/** Página inicial do administrador. */
public class PainelPage extends Pagina {

    public static final String CAMINHO = "/admin/home";

    private static final By TITULO = By.tagName("h1");

    public PainelPage(Navegador navegador) {
        super(navegador);
    }

    public List<String> titulo() {
        return textos(TITULO);
    }
}
