package estrategia;

public class AreaRetangulo implements AreaStrategy {
    private double largura;
    private double altura;

    public AreaRetangulo(double largura, double altura) {
        this.largura = largura;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return largura * altura;
    }
}
