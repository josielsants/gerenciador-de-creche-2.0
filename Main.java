public class Main {
    public static void main(String[] args) {
        Aplicativo app = new Aplicativo();

        app.adicionarPessoa(new Aluno("João", "123.456.789-00", 20, "Engenharia"));
        app.adicionarPessoa(new Professor("Maria", "987.654.321-00", 40, "Matemática"));
        app.adicionarPessoa(new Coordenador("Carlos", "111.222.333-44", 50));
        app.adicionarPessoa(new Funcionario("Ana", "555.666.777-88", 35, "Secretaria"));
        app.adicionarPessoa(new Cuidador("Pedro", "999.888.777-66", 28));
        app.adicionarPessoa(new Responsavel("José", "444.333.222-11", 45, "João"));

        app.listarPessoas();
    }
}