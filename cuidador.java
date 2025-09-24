public class Cuidador extends Pessoa {
    public Cuidador(String nome, String cpf, int idade) {
        super(nome, cpf, idade);
    }

    @Override
    public void apresentar() {
        System.out.println("Sou o cuidador " + getNome() + ", tenho " + getIdade() + " anos.");
    }
}