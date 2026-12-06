public class Retangulo {
    private final double base;
    private final double altura;

    public Retangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }

    public double calcularArea() {
        return base * altura;
    }

    public double calcularDiagonal() {
        return Math.hypot(base, altura);
    }

    @Override
    public String toString() {
        return String.format(
                "Retângulo: base=%.2f, altura=%.2f, área=%.2f, diagonal=%.2f",
                base, altura, calcularArea(), calcularDiagonal());
    }
}
