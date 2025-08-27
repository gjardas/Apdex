// Guilherme Ferreira Jardim, RM 556814

import org.example.Apdex;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ApdexTest {

    private Apdex apdex;

    @BeforeEach
    public void setUp() {
        apdex = new Apdex();
    }

    @Test
    public void validarApdexExcelente() {
        int satisfactory = 523425;
        int tolerable = 33389;
        float score = apdex.calcularApdex(satisfactory, tolerable);
        Assertions.assertTrue(score >= 0.94 && score <= 1.0);
        Assertions.assertEquals("Excelente", apdex.classificarApdex(score));
    }

    @Test
    public void validarApdexBom() {
        int satisfactory = 473950;
        int tolerable = 58654;
        float score = apdex.calcularApdex(satisfactory, tolerable);
        Assertions.assertTrue(score >= 0.85 && score <= 0.93);
        Assertions.assertEquals("Bom", apdex.classificarApdex(score));
    }

    @Test
    public void validarApdexRazoavel() {
        int satisfactory = 389770;
        int tolerable = 100000;
        float score = apdex.calcularApdex(satisfactory, tolerable);
        Assertions.assertTrue(score >= 0.70 && score <= 0.84);
        Assertions.assertEquals("Razoável", apdex.classificarApdex(score));
    }

    @Test
    public void validarApdexRuim() {
        int satisfactory = 278400;
        int tolerable = 58654;
        float score = apdex.calcularApdex(satisfactory, tolerable);
        Assertions.assertTrue(score >= 0.50 && score <= 0.69);
        Assertions.assertEquals("Ruim", apdex.classificarApdex(score));
    }

    @Test
    public void validarApdexInaceitavel() {
        int satisfactory = 200000;
        int tolerable = 1000;
        float score = apdex.calcularApdex(satisfactory, tolerable);
        Assertions.assertTrue(score >= 0.0 && score <= 0.49);
        Assertions.assertEquals("Inaceitável", apdex.classificarApdex(score));
    }
}