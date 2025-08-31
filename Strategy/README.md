# Padrão Strategy - Cálculo de Áreas Geométricas 🧠📐

Este projeto demonstra o uso do padrão de projeto **Strategy** em Java, utilizando como contexto lúdico o cálculo de áreas de figuras geométricas.

## ✅ O que o programa faz:

- Define uma interface comum (`AreaStrategy`) para cálculo de área.
- Implementa estratégias específicas para:
  - Retângulo
  - Triângulo
  - Círculo
- Permite alternar a estratégia em tempo de execução através da classe `CalculadoraDeArea`.

## 💡 Exemplo de uso:

```java
calculadora.setEstrategia(new AreaRetangulo(5, 3));
System.out.println(calculadora.calcular()); // Saída: 15.0
```

## 📁 Estrutura

```
└─ Strategy
   ├─ README.md
   ├─ lib
   └─ src
      ├─ App.java
      └─ estrategia
         ├─ AreaCirculo.java
         ├─ AreaQuadrado.java
         ├─ AreaRetangulo.java
         ├─ AreaStrategy.java
         ├─ AreaTriangulo.java
         └─ CalculadorDeArea.java
```

## Como Executar

```
javac src/*.java
java src.App
```