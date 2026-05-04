public class ex38 {
    public static void main(String[] args) {
        Circulo c = new Circulo();
        Quadrado q = new Quadrado();

        c.desenhar();
        q.desenhar();
    }
}

class Forma {
    public void desenhar() {
        System.out.println("Desenhando uma forma genérica...");
    }
}

class Circulo extends Forma {
    @Override
    public void desenhar() {
        System.out.println("Desenhando um círculo: ◯");
    }
}
    class Quadrado extends Forma {
        @Override
        public void desenhar() {
            System.out.println("Desenhando um quadrado: □");
        }
}
