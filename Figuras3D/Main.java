public class Main {
    public static void main(String[] args) {
        Figura3D[] figuras = {
            new Esfera(3.0),
            new Cubo(3.0)
        };

        for (Figura3D figura : figuras) {
            System.out.println(figura);
        }
    }
}
