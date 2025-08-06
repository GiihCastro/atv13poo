package sistema.academico;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno(
                "Giih Castro",
                "111.222.333-44",
                "19/05/2006",
                "202501A",
                "Engenharia de Computação"
        );

        Professor prof1 = new Professor();
        prof1.setNome("Prof. Rebeca");
        prof1.setCpf("999.888.777-66");
        prof1.setDataNascimento("25/09/1990");
        prof1.setEspecialidade("POO");
        prof1.setSalario(8500.00);

        aluno1.exibirDados();
        System.out.println();
        prof1.exibirDados();
    }
}
