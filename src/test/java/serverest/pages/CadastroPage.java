package serverest.pages;

import org.openqa.selenium.By;
import serverest.model.Usuario;
import serverest.support.Navegador;

/** Cadastro feito pela própria pessoa, sem estar logada. */
public class CadastroPage extends Pagina {

    private static final By NOME = testId("nome");
    private static final By EMAIL = testId("email");
    private static final By SENHA = testId("password");
    private static final By ADMINISTRADOR = testId("checkbox");
    private static final By CADASTRAR = testId("cadastrar");

    public CadastroPage(Navegador navegador) {
        super(navegador);
    }

    public void abrir() {
        navegador.abrir("/cadastrarusuarios");
    }

    public void cadastrar(Usuario usuario) {
        digitar(NOME, usuario.nome());
        digitar(EMAIL, usuario.email());
        digitar(SENHA, usuario.password());
        if (Boolean.parseBoolean(usuario.administrador())) {
            clicar(ADMINISTRADOR);
        }
        clicar(CADASTRAR);
    }

    public void cadastrarSemPreencher() {
        clicar(CADASTRAR);
    }
}
