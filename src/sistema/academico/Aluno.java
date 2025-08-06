package sistema.academico;

public class Aluno extends Pessoa {
    private String matricula;
    private String curso;

    public Aluno() {
        super();
    }

    public Aluno(String nome, String cpf, String dataNascimento, String matricula, String curso) {
        super(nome, cpf, dataNascimento);
        this.matricula = matricula;
        this.curso = curso;
    }

    public void exibirDados() {
        System.out.println("--- DADOS DO ALUNO ---");
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Data de Nascimento: " + getDataNascimento());
        System.out.println("Matrícula: " + this.matricula);
        System.out.println("Curso: " + this.curso);
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }
}
