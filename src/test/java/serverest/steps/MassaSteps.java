package serverest.steps;

import io.cucumber.java.pt.Dado;
import serverest.pages.LoginPage;
import serverest.pages.LojaPage;
import serverest.support.ApiServeRest;
import serverest.support.Contexto;
import serverest.support.MassaDeTeste;
import serverest.support.Navegador;

/** Pontos de partida. São criados pela API, para que a tela só seja usada no que o cenário testa. */
public class MassaSteps {

    private final Contexto contexto;
    private final MassaDeTeste massa;
    private final ApiServeRest api;
    private final Navegador navegador;
    private final LoginPage login;
    private final LojaPage loja;

    public MassaSteps(Contexto contexto, MassaDeTeste massa, ApiServeRest api, Navegador navegador,
                      LoginPage login, LojaPage loja) {
        this.contexto = contexto;
        this.massa = massa;
        this.api = api;
        this.navegador = navegador;
        this.login = login;
        this.loja = loja;
    }

    @Dado("que existe um cliente cadastrado")
    public void clienteCadastrado() {
        contexto.usuario = massa.usuarioCadastrado(false);
    }

    @Dado("que existe um administrador cadastrado")
    public void administradorCadastrado() {
        contexto.usuario = massa.usuarioCadastrado(true);
    }

    @Dado("que existe um produto cadastrado")
    public void produtoCadastrado() {
        contexto.produto = massa.produtoCadastrado();
    }

    @Dado("que existem dois produtos cadastrados")
    public void doisProdutosCadastrados() {
        contexto.produto = massa.produtoCadastrado();
        contexto.outroProduto = massa.produtoCadastrado();
    }

    @Dado("que estou na loja como cliente")
    public void logadoComoCliente() {
        clienteCadastrado();
        iniciarSessao();
        loja.abrir();
    }

    @Dado("que estou logado como administrador")
    public void logadoComoAdministrador() {
        administradorCadastrado();
        iniciarSessao();
    }

    /** Faz o login pela API e guarda o token onde o front espera encontrá-lo. */
    private void iniciarSessao() {
        String token = api.login(contexto.usuario);
        login.abrir();
        navegador.guardarNoLocalStorage("serverest/userToken", token);
        navegador.guardarNoLocalStorage("serverest/userEmail", contexto.usuario.email());
    }
}
