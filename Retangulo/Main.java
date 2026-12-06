public class Main {
    public static void main(String[] args) {
        Retangulo[] formas = {
            new Retangulo(5.0, 3.0),
            new Quadrado(4.0)
        };

        for (Retangulo forma : formas) {
            System.out.println(forma);
        }
    }
}
