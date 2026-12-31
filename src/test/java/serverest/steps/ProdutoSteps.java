package serverest.steps;

import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import serverest.model.Produto;
import serverest.pages.CadastroProdutoPage;
import serverest.pages.ListaDeProdutosPage;
import serverest.pages.LojaPage;
import serverest.support.ApiServeRest;
import serverest.support.Contexto;
import serverest.support.Espera;
import serverest.support.MassaDeTeste;

import java.util.List;

public class ProdutoSteps {

    private final Contexto contexto;
    private final MassaDeTeste massa;
    private final ApiServeRest api;
    private final CadastroProdutoPage cadastro;
    private final ListaDeProdutosPage lista;
    private final LojaPage loja;

    public ProdutoSteps(Contexto contexto, MassaDeTeste massa, ApiServeRest api,
                        CadastroProdutoPage cadastro, ListaDeProdutosPage lista, LojaPage loja) {
        this.contexto = contexto;
        this.massa = massa;
        this.api = api;
        this.cadastro = cadastro;
        this.lista = lista;
        this.loja = loja;
    }

    @Quando("cadastro um produto")
    public void cadastrarProduto() {
        contexto.produto = massa.novoProduto();
        cadastro.abrir();
        cadastro.cadastrar(contexto.produto);
    }

    @Quando("tento cadastrar outro produto com o mesmo nome")
    public void cadastrarNomeRepetido() {
        cadastro.abrir();
        cadastro.cadastrar(contexto.produto);
    }

    @Quando("excluo o primeiro produto")
    public void excluirProduto() {
        lista.abrir();
        lista.excluir(contexto.produto.nome());
    }

    @Quando("pesquiso pelo nome do primeiro produto")
    public void pesquisarProduto() {
        loja.pesquisar(contexto.produto.nome());
    }

    @Entao("vejo o produto na lista com os dados que informei")
    public void vejoOProdutoNaLista() {
        Produto produto = contexto.produto;
        List<String> informado = List.of(produto.nome(), String.valueOf(produto.preco()),
                produto.descricao(), String.valueOf(produto.quantidade()));
        Espera.ateSer(informado, () -> lista.dadosDoProduto(produto.nome()));
    }

    /**
     * A tabela fica vazia enquanto recarrega. Conferir que o segundo produto continua
     * nela garante que o primeiro sumiu por ter sido excluído, e não por falta de carga.
     */
    @Entao("vejo na lista só o segundo produto")
    public void vejoSoOSegundoProduto() {
        List<String> criados = List.of(contexto.produto.nome(), contexto.outroProduto.nome());
        Espera.ateSer(List.of(contexto.outroProduto.nome()),
                () -> lista.nomes().stream().filter(criados::contains).toList());
    }

    @Entao("o primeiro produto não existe mais na API")
    public void produtoNaoExisteNaApi() {
        Espera.ateSer(List.of(), () -> api.produtosComNome(contexto.produto.nome()));
    }

    @Entao("a loja mostra só esse produto")
    public void lojaMostraSoOProduto() {
        Espera.ateSer(List.of(contexto.produto.nome()), loja::produtos);
    }
}
