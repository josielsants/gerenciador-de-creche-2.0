public class Responsavel extends Pessoa {
    private String alunoRelacionado;

    public Responsavel(String nome, String cpf, int idade, String alunoRelacionado) {
        super(nome, cpf, idade);
        this.alunoRelacionado = alunoRelacionado;
    }

    public String getAlunoRelacionado() {
        return alunoRelacionado;
    }

    public void setAlunoRelacionado(String alunoRelacionado) {
        this.alunoRelacionado = alunoRelacionado;
    }

    @Override
    public void apresentar() {
        System.out.println("Sou o responsável " + getNome() + ", responsável pelo aluno " + alunoRelacionado);
    }
}