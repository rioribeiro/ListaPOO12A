public class Cubo extends Figura3D {
    private final double lado;

    public Cubo(double lado) {
        this.lado = lado;
    }

    public double getLado() {
        return lado;
    }

    @Override
    public double getVolume() {
        return Math.pow(lado, 3);
    }

    @Override
    public String toString() {
        return String.format("Cubo: lado=%.2f, volume=%.2f", lado, getVolume());
    }
}
