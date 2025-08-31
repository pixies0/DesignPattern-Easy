package estrategia;

public class AreaTriangulo implements AreaStrategy {
    private double base;
    private double altura;

    public AreaTriangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }
}
