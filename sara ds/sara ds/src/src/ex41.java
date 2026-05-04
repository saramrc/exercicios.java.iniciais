abstract class InstrumentoMusical {
    public abstract void tocar();
}

class Violao extends InstrumentoMusical {
    @Override
    public void tocar() {
        System.out.println("O violão está tocando: Do-Ré-Mi!");
    }
}
public class ex41 {
    public static void main(String[] args) {
        Violao meuViolao = new Violao();
        meuViolao.tocar();
    }
}
