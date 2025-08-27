// Guilherme Ferreira Jardim, RM 556814git remote add origin https://github.com/gjardas/Apdex.git

package org.example;

public class Apdex {

    private static final int total_samples = 556814;

    public float calcularApdex(int satisfactory, int tolerable) {
        if (satisfactory < 0 || tolerable < 0 || (satisfactory + tolerable) > total_samples) {
            throw new IllegalArgumentException("Valores de amostras inválidos.");
        }
        return (float) (satisfactory + (tolerable / 2.0)) / total_samples;
    }

    public String classificarApdex(float score) {
        if (score >= 0.94 && score <= 1.0) {
            return "Excelente";
        } else if (score >= 0.85 && score <= 0.93) {
            return "Bom";
        } else if (score >= 0.70 && score <= 0.84) {
            return "Razoável";
        } else if (score >= 0.50 && score <= 0.69) {
            return "Ruim";
        } else {
            return "Inaceitável";
        }
    }
}