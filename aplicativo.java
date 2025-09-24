import java.util.ArrayList;
import java.util.List;

public class Aplicativo {
    private List<Pessoa> pessoas = new ArrayList<>();

    public void adicionarPessoa(Pessoa p) {
        pessoas.add(p);
    }

    public void listarPessoas() {
        System.out.println("=== LISTA DE PESSOAS ===");
        for (Pessoa p : pessoas) {
            p.apresentar();
            System.out.println("---");
        }
        System.out.println("Total de pessoas: " + pessoas.size());
    }

    public int getTotalPessoas() {
        return pessoas.size();
    }

    public void removerPessoa(Pessoa p) {
        pessoas.remove(p);
    }
}