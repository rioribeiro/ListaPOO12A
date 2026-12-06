public class Main {
    public static void main(String[] args) {
        Frete[] fretes = {
            new Frete(120.0, 10.0),
            new FreteExpresso(120.0, 10.0, 500.0)
        };

        for (Frete frete : fretes) {
            System.out.println(frete);
        }
    }
}
