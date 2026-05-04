abstract class Pessoa {
    public abstract void profissao();

    public void respirar() {
        System.out.println("Respirando...");
    }
}

class Medico extends Pessoa {
    @Override
    public void profissao() {
        System.out.println("Eu sou um médico. Minha profissão é cuidar da saúde e salvar vidas.");
    }
}

public class ex42 {
    public static void main(String[] args) {
    Medico doutor = new Medico();

    doutor.profissao();

    doutor.respirar();
    }
}
