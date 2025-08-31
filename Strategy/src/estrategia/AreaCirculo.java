package estrategia;

public class AreaCirculo implements AreaStrategy {
    private double raio;

    public AreaCirculo(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }
}
