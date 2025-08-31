import estrategia.AreaQuadrado;
import estrategia.AreaRetangulo;
import estrategia.AreaTriangulo;
import estrategia.AreaCirculo;

import estrategia.CalculadorDeArea;

public class App {
    public static void main(String[] args) throws Exception {
        CalculadorDeArea calculador = new CalculadorDeArea();

        calculador.setEstrategia(new AreaQuadrado(4));
        System.out.println("Área do Quadrado: " + calculador.calcular());

        calculador.setEstrategia(new AreaRetangulo(4, 5));
        System.out.println("Área do Retângulo: " + calculador.calcular());

        calculador.setEstrategia(new AreaTriangulo(4, 5));
        System.out.println("Área do Triângulo: " + calculador.calcular());

        calculador.setEstrategia(new AreaCirculo(3));
        System.out.println("Área do Círculo: " + calculador.calcular());
    }
}
