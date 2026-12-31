package serverest.steps;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import serverest.model.Produto;
import serverest.pages.ListaDeComprasPage;
import serverest.pages.ListaDeComprasPage.Item;
import serverest.pages.LojaPage;
import serverest.support.Contexto;
import serverest.support.Espera;

import java.util.List;

public class ListaDeComprasSteps {

    private final Contexto contexto;
    private final LojaPage loja;
    private final ListaDeComprasPage lista;

    public ListaDeComprasSteps(Contexto contexto, LojaPage loja, ListaDeComprasPage lista) {
        this.contexto = contexto;
        this.loja = loja;
        this.lista = lista;
    }

    @Dado("que adicionei o produto na lista de compras")
    @Quando("adiciono o produto na lista de compras")
    public void adicionarProduto() {
        loja.adicionarNaLista(contexto.produto.nome());
    }

    @Dado("que aumentei a quantidade do produto")
    @Quando("aumento a quantidade do produto")
    public void aumentarQuantidade() {
        lista.aumentarQuantidade();
    }

    @Quando("diminuo a quantidade do produto")
    public void diminuirQuantidade() {
        lista.diminuirQuantidade();
    }

    @Quando("limpo a lista de compras")
    public void limparLista() {
        lista.limpar();
    }

    /** O valor do item precisa acompanhar a quantidade. */
    @Entao("a lista de compras mostra {int} unidade(s) do produto")
    public void listaMostraOProduto(int quantidade) {
        Produto produto = contexto.produto;
        Espera.ateSer(List.of(new Item(produto.nome(), quantidade, produto.preco() * quantidade)), lista::itens);
    }

    @Entao("a lista de compras fica vazia")
    public void listaFicaVazia() {
        Espera.ateSer(List.of("Seu carrinho está vazio"), lista::avisoDeListaVazia);
    }
}
