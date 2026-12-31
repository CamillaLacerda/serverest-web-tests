package serverest.support;

import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;
import java.util.function.Supplier;

/**
 * Espera a tela chegar ao estado esperado, sem pausas fixas. Se não chegar,
 * o teste falha mostrando o que se esperava e o que estava na tela.
 */
public final class Espera {

    public static final Duration LIMITE = Duration.ofSeconds(10);

    private Espera() {
    }

    public static <T> void ateSer(T esperado, Supplier<T> valorNaTela) {
        try {
            new FluentWait<>(valorNaTela)
                    .withTimeout(LIMITE)
                    .pollingEvery(Duration.ofMillis(200))
                    .ignoring(StaleElementReferenceException.class)
                    .until(valor -> esperado.equals(valor.get()));
        } catch (TimeoutException e) {
            throw new AssertionError("Esperado: <" + esperado + ">, na tela: <" + valorNaTela.get() + ">", e);
        }
    }
}
