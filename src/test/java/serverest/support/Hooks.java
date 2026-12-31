package serverest.support;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;

/** Roda depois de cada cenário, mesmo quando ele falha. */
public class Hooks {

    private final Navegador navegador;
    private final MassaDeTeste massa;

    public Hooks(Navegador navegador, MassaDeTeste massa) {
        this.navegador = navegador;
        this.massa = massa;
    }

    // Os hooks @After rodam do maior "order" para o menor: a tela é capturada
    // antes de o navegador fechar, e os dados são apagados por último.
    @After(order = 3)
    public void capturarTelaSeFalhou(Scenario cenario) {
        if (cenario.isFailed() && navegador.estaAberto()) {
            cenario.attach(navegador.capturarTela(), "image/png", "Tela no momento da falha");
        }
    }

    @After(order = 2)
    public void fecharNavegador() {
        navegador.fechar();
    }

    @After(order = 1)
    public void apagarMassa() {
        massa.limpar();
    }
}
