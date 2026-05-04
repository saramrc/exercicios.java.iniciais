abstract class Animalex45 {
    public abstract void alimentacao();
}
class Leao extends Animalex45 {
    @Override
    public void alimentacao() {
        System.out.println("O leão é carnívoro: se alimenta de carne.");
    }
}
public class ex45 {
    public static void main(String[] args) {
        Leao reiDaSelva = new Leao();
        reiDaSelva.alimentacao();
    }
}
