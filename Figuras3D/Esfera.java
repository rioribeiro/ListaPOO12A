public class Esfera extends Figura3D {
    private final double raio;

    public Esfera(double raio) {
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    @Override
    public double getVolume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(raio, 3);
    }

    @Override
    public String toString() {
        return String.format("Esfera: raio=%.2f, volume=%.2f", raio, getVolume());
    }
}
