package estrategia;

public class CalculadorDeArea {
    private AreaStrategy estrategia;

    public void setEstrategia(AreaStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public double calcular() {
        if (estrategia == null) {
            throw new IllegalStateException("Estratégia não definida");
        }

        double resultado = estrategia.calcularArea();

        // Segurança nunca é demais.
        if (Double.isNaN(resultado) || Double.isInfinite(resultado) || resultado <= 0) {
            throw new IllegalStateException("Resultado de área inválido: " + resultado);
        }

        return resultado;
    }
}
