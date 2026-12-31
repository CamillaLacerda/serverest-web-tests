package serverest;

import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

/** Ponto de entrada: executa todos os arquivos .feature. */
@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
public class ExecutarCenariosTest {
}
