public class Coordenador extends Pessoa {
    public Coordenador(String nome, String cpf, int idade) {
        super(nome, cpf, idade);
    }

    @Override
    public void apresentar() {
        System.out.println("Sou o coordenador " + getNome() + ", tenho " + getIdade() + " anos.");
    }
}