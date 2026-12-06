public class Frete {
    private final double distancia;
    private final double peso;

    public Frete(double distancia, double peso) {
        this.distancia = distancia;
        this.peso = peso;
    }

    public double getDistancia() {
        return distancia;
    }

    public double getPeso() {
        return peso;
    }

    public double valorFrete() {
        return distancia * peso * 0.01;
    }

    @Override
    public String toString() {
        return String.format(
                "Frete: distância=%.2f km, peso=%.2f kg, valor=R$ %.2f",
                distancia, peso, valorFrete());
    }
}
