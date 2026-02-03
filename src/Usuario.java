import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nome;
    private int id;
    private List<Livro> livrosEmprestados; // Lista para os objetos

    public Usuario(String nome, int id) {
        this.nome = nome;
        this.id = id;
        this.livrosEmprestados = new ArrayList<>(); // Inicializa a lista vazia
    }

    //adiciona o livro
    public void adicionarLivroNaLista(Livro livro) {
        this.livrosEmprestados.add(livro);
    }

    //remove o livro
    public void removerLivroDaLista(Livro livro) {
        this.livrosEmprestados.remove(livro);
    }

    // Getters
    public String getNome() { return nome; }
    public List<Livro> getLivrosEmprestados() { return livrosEmprestados; }
}