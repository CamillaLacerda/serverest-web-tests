package serverest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import serverest.support.Navegador;

import java.util.List;
import java.util.regex.Pattern;

/** Produtos que o cliente separou para comprar. */
public class ListaDeComprasPage extends Pagina {

    /** "preco" é o valor mostrado no item: preço do produto vezes a quantidade. */
    public record Item(String nome, int quantidade, int preco) {
    }

    private static final By ITENS = By.cssSelector(".card-body");
    private static final By NOME = testId("shopping-cart-product-name");
    private static final By PRECO = By.xpath(".//p[starts-with(., 'Preço')]");
    private static final By QUANTIDADE = testId("shopping-cart-product-quantity");
    private static final By AUMENTAR = testId("product-increase-quantity");
    private static final By DIMINUIR = testId("product-decrease-quantity");
    private static final By LIMPAR = testId("limparLista");
    private static final By AVISO_DE_LISTA_VAZIA = testId("shopping-cart-empty-message");

    public ListaDeComprasPage(Navegador navegador) {
        super(navegador);
    }

    public List<Item> itens() {
        return navegador.driver().findElements(ITENS).stream()
                .map(item -> new Item(
                        texto(item, NOME, "Produto:"),
                        Integer.parseInt(texto(item, QUANTIDADE, "Total:")),
                        Integer.parseInt(texto(item, PRECO, "Preço R$"))))
                .toList();
    }

    public List<String> avisoDeListaVazia() {
        return textos(AVISO_DE_LISTA_VAZIA);
    }

    public void aumentarQuantidade() {
        clicar(AUMENTAR);
    }

    public void diminuirQuantidade() {
        clicar(DIMINUIR);
    }

    public void limpar() {
        clicar(LIMPAR);
    }

    private static String texto(WebElement item, By campo, String rotulo) {
        return item.findElement(campo).getText().replaceFirst(Pattern.quote(rotulo), "").trim();
    }
}
