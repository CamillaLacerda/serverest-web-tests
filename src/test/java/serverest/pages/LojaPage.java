package serverest.pages;

import org.openqa.selenium.By;
import serverest.support.Navegador;

import java.util.List;

/** Página inicial do cliente, com os produtos à venda. */
public class LojaPage extends Pagina {

    public static final String CAMINHO = "/home";

    private static final By TITULO = By.tagName("h1");
    private static final By NOMES_DOS_PRODUTOS = By.cssSelector(".card .card-title");
    private static final By PESQUISA = testId("pesquisar");
    private static final By BOTAO_PESQUISAR = testId("botaoPesquisar");

    public LojaPage(Navegador navegador) {
        super(navegador);
    }

    public void abrir() {
        navegador.abrir(CAMINHO);
    }

    public List<String> titulo() {
        return textos(TITULO);
    }

    public List<String> produtos() {
        return textos(NOMES_DOS_PRODUTOS);
    }

    public void pesquisar(String nome) {
        digitar(PESQUISA, nome);
        clicar(BOTAO_PESQUISAR);
    }

    /** O front abre a lista de compras logo depois do clique. */
    public void adicionarNaLista(String produto) {
        clicar(By.xpath("//div[contains(@class,'card-body')][h5='" + produto + "']"
                + "//button[@data-testid='adicionarNaLista']"));
    }
}
