package estrategia;

public class AreaQuadrado implements AreaStrategy {
    private double lado;

    public AreaQuadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }
}
