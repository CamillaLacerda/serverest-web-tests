package serverest.steps;

import io.cucumber.java.pt.Quando;
import serverest.pages.CadastroPage;
import serverest.support.Contexto;
import serverest.support.MassaDeTeste;

public class CadastroSteps {

    private final Contexto contexto;
    private final MassaDeTeste massa;
    private final CadastroPage cadastro;

    public CadastroSteps(Contexto contexto, MassaDeTeste massa, CadastroPage cadastro) {
        this.contexto = contexto;
        this.massa = massa;
        this.cadastro = cadastro;
    }

    @Quando("me cadastro como cliente")
    public void cadastrarCliente() {
        contexto.usuario = massa.novoUsuario(false);
        preencherCadastro();
    }

    @Quando("me cadastro como administrador")
    public void cadastrarAdministrador() {
        contexto.usuario = massa.novoUsuario(true);
        preencherCadastro();
    }

    /** Usa o cliente que já existe no contexto do cenário. */
    @Quando("tento me cadastrar com o mesmo e-mail")
    public void cadastrarEmailRepetido() {
        preencherCadastro();
    }

    @Quando("tento me cadastrar sem preencher os campos")
    public void cadastrarSemPreencher() {
        cadastro.abrir();
        cadastro.cadastrarSemPreencher();
    }

    private void preencherCadastro() {
        cadastro.abrir();
        cadastro.cadastrar(contexto.usuario);
    }
}
