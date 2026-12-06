public class FreteExpresso extends Frete {
    private final double seguro;

    public FreteExpresso(double distancia, double peso, double seguro) {
        super(distancia, peso);
        this.seguro = seguro;
    }

    public double getSeguro() {
        return seguro;
    }

    @Override
    public double valorFrete() {
        return 2 * super.valorFrete() + seguro * 0.01;
    }

    @Override
    public String toString() {
        return String.format(
                "Frete expresso: distância=%.2f km, peso=%.2f kg, seguro=R$ %.2f, valor=R$ %.2f",
                getDistancia(), getPeso(), seguro, valorFrete());
    }
}
