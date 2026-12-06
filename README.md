# ListaPOO12A - Herança e Polimorfismo em Java

Implementação das três atividades da Lista 12A:

1. **Retângulo e quadrado**: `Quadrado` herda de `Retangulo`; são calculadas área e diagonal.
2. **Frete**: `FreteExpresso` herda de `Frete` e sobrescreve o cálculo para incluir o dobro do frete comum e 1% do seguro.
3. **Figuras 3D**: `Figura3D` é abstrata; `Esfera` e `Cubo` implementam o cálculo de volume.

Cada pasta contém as classes da atividade e um `Main` para executá-la. Para compilar e executar, abra o terminal na pasta desejada e rode:

```text
javac *.java
java Main
```

Os exemplos usam referências do tipo-base para mostrar o polimorfismo. A esfera usa a fórmula `4/3 * π * raio³`.