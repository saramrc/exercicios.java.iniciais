public class ex40 {
    public static void main(String[] args) {
        Futebol meuFut = new Futebol();
        Basquete meuBasquete = new Basquete();

        meuFut.jogar();
        meuBasquete.jogar();
    }
}

    class Esporte {
        public void jogar() {
            System.out.println("Praticando um esporte...");
        }
    }
    class Futebol extends Esporte {
        @Override
        public void jogar() {
            System.out.println("Jogando futebol: Chutando a bola para o gol!");
        }
    }
    class Basquete extends Esporte {
        @Override
        public void jogar() {
            System.out.println("Jogando basquete: Arremessando a bola na cesta!");
        }
    }
