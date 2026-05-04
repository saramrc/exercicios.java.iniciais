abstract class Veiculo {
    public abstract String tipoCombustivel();
}

class Moto extends Veiculo {
    @Override
    public String tipoCombustivel() {
        return "Gasolina ou Flex";
    }
}

public class ex44 {
    public static void main(String[] args) {
        Moto minhaMoto = new Moto();

        System.out.println("O tipo de combustível da moto é: " + minhaMoto.tipoCombustivel());
    }
}
