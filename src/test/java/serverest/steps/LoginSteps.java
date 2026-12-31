package serverest.steps;

import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import serverest.pages.LoginPage;
import serverest.pages.LojaPage;
import serverest.pages.PainelPage;
import serverest.support.Contexto;
import serverest.support.Espera;

import java.util.List;

public class LoginSteps {

    private final Contexto contexto;
    private final LoginPage login;
    private final LojaPage loja;
    private final PainelPage painel;

    public LoginSteps(Contexto contexto, LoginPage login, LojaPage loja, PainelPage painel) {
        this.contexto = contexto;
        this.login = login;
        this.loja = loja;
        this.painel = painel;
    }

    @Quando("faço login com os dados corretos")
    public void loginCorreto() {
        login.abrir();
        login.entrar(contexto.usuario.email(), contexto.usuario.password());
    }

    @Quando("faço login com a senha errada")
    public void loginComSenhaErrada() {
        login.abrir();
        login.entrar(contexto.usuario.email(), "outra-senha");
    }

    @Quando("tento entrar sem preencher os campos")
    public void loginSemPreencher() {
        login.abrir();
        login.entrarSemPreencher();
    }

    @Quando("abro a loja sem fazer login")
    public void abrirLojaSemLogin() {
        loja.abrir();
    }

    @Entao("vejo a página inicial da loja")
    public void vejoALoja() {
        Espera.ateSer(LojaPage.CAMINHO, loja::caminho);
        Espera.ateSer(List.of("Serverest Store"), loja::titulo);
    }

    @Entao("vejo o painel do administrador")
    public void vejoOPainel() {
        Espera.ateSer(PainelPage.CAMINHO, painel::caminho);
        Espera.ateSer(List.of("Bem Vindo " + contexto.usuario.nome()), painel::titulo);
    }

    @Entao("continuo na página de login")
    @Entao("sou levado para a página de login")
    public void vejoOLogin() {
        Espera.ateSer(LoginPage.CAMINHO, login::caminho);
    }

    /** Vale para qualquer página: os avisos têm sempre o mesmo formato. */
    @Entao("vejo a mensagem:")
    @Entao("vejo as mensagens:")
    public void vejoAsMensagens(List<String> mensagens) {
        Espera.ateSer(mensagens, login::mensagens);
    }
}
