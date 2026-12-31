package serverest.pages;

import org.openqa.selenium.By;
import serverest.support.Navegador;

import java.util.List;

/** Tabela de produtos, na área do administrador. */
public class ListaDeProdutosPage extends Pagina {

    private static final By NOMES = By.cssSelector("tbody tr td:first-child");

    public ListaDeProdutosPage(Navegador navegador) {
        super(navegador);
    }

    public void abrir() {
        navegador.abrir("/admin/listarprodutos");
    }

    public List<String> nomes() {
        return textos(NOMES);
    }

    /** Nome, preço, descrição e quantidade do produto. Vazio se ele não está na tabela. */
    public List<String> dadosDoProduto(String nome) {
        return textos(By.xpath(linha(nome) + "/td[position() <= 4]"));
    }

    public void excluir(String nome) {
        clicar(By.xpath(linha(nome) + "//button[normalize-space()='Excluir']"));
    }

    private static String linha(String nome) {
        return "//tbody/tr[td[1]='" + nome + "']";
    }
}
