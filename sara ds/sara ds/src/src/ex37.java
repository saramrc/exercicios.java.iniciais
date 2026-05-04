public class ex37 {
    public static void main(String[] args) {
        Carro meuCarro = new Carro();

        meuCarro.mover();
    }
}

class Transporte {
    public void mover() {
        System.out.println("O transporte está se movendo");
    }
}

class Carro extends Transporte {
    @Override
    public void mover() {
        System.out.println("O carro está em movimento!");
    }
}
