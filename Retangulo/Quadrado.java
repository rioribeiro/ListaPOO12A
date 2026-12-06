public class Quadrado extends Retangulo {
    public Quadrado(double lado) {
        super(lado, lado);
    }

    @Override
    public String toString() {
        return String.format(
                "Quadrado: lado=%.2f, área=%.2f, diagonal=%.2f",
                getBase(), calcularArea(), calcularDiagonal());
    }
}
