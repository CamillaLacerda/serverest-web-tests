package serverest.pages;

import org.openqa.selenium.By;
import serverest.model.Produto;
import serverest.support.Navegador;

/** Cadastro de produto, na área do administrador. */
public class CadastroProdutoPage extends Pagina {

    private static final By NOME = testId("nome");
    private static final By PRECO = testId("preco");
    private static final By DESCRICAO = testId("descricao");
    private static final By QUANTIDADE = testId("quantity");
    // O identificador está escrito assim, sem o "r", no código do front.
    private static final By CADASTRAR = testId("cadastarProdutos");

    public CadastroProdutoPage(Navegador navegador) {
        super(navegador);
    }

    public void abrir() {
        navegador.abrir("/admin/cadastrarprodutos");
    }

    public void cadastrar(Produto produto) {
        digitar(NOME, produto.nome());
        digitar(PRECO, String.valueOf(produto.preco()));
        digitar(DESCRICAO, produto.descricao());
        digitar(QUANTIDADE, String.valueOf(produto.quantidade()));
        clicar(CADASTRAR);
    }
}
