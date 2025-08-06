package sistema.academico;

public class Professor extends Pessoa {
    private String especialidade;
    private double salario;

    public Professor() {
        super();
    }

    public Professor(String nome, String cpf, String dataNascimento, String especialidade, double salario) {
        super(nome, cpf, dataNascimento);
        this.especialidade = especialidade;
        this.salario = salario;
    }

    public void exibirDados() {
        System.out.println("--- DADOS DO PROFESSOR ---");
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Data de Nascimento: " + getDataNascimento());
        System.out.println("Especialidade: " + this.especialidade);
        System.out.printf("Salário: R$ %.2f\n", this.salario);
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}