public class Funcionario extends Pessoa {
    private String setor;

    public Funcionario(String nome, String cpf, int idade, String setor) {
        super(nome, cpf, idade);
        this.setor = setor;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    @Override
    public void apresentar() {
        System.out.println("Sou o funcionário " + getNome() + ", do setor " + setor);
    }
}