public class ex39 {
    public static void main(String[] args) {
        Professor prof = new Professor();

        prof.trabalhar();
    }
}

class Funcionario {
    public void trabalhar() {
        System.out.println("O funcionário está realizando suas tarefas.");
    }
}

class Professor extends Funcionario {
    @Override
    public void trabalhar() {
        System.out.println("Professor ensinando Java!");
    }
}
