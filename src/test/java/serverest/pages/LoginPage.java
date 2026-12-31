package serverest.pages;

import org.openqa.selenium.By;
import serverest.support.Navegador;

public class LoginPage extends Pagina {

    public static final String CAMINHO = "/login";

    private static final By EMAIL = testId("email");
    private static final By SENHA = testId("senha");
    private static final By ENTRAR = testId("entrar");

    public LoginPage(Navegador navegador) {
        super(navegador);
    }

    public void abrir() {
        navegador.abrir(CAMINHO);
    }

    public void entrar(String email, String senha) {
        digitar(EMAIL, email);
        digitar(SENHA, senha);
        clicar(ENTRAR);
    }

    public void entrarSemPreencher() {
        clicar(ENTRAR);
    }
}
