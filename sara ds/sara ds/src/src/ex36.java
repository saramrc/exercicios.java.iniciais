class Animal {
    public void emitirSom() {
        System.out.println("O animal emite um som:");
    }
}

class Cachorro extends Animal {
    @Override
    public void emitirSom() {
        System.out.println("Au Au!");
    }
}
public class ex36 {
    public static void main(String[] args) {

        Animal generico = new Animal();
        generico.emitirSom();

        Cachorro meuDog = new Cachorro();
        meuDog.emitirSom();
    }
}
