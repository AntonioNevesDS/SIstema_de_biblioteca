import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    List<Livro>acervo = new ArrayList<>();

    List<Usuario>usuarios = new ArrayList<>();

    public void cadastrarLivro(Livro novoLivro){
        acervo.add(novoLivro);
         System.out.println("Livro " + novoLivro.getTitulo() + " Cadastrado com sucesso");
    }

     public void emprestarLivro(Usuario usuario, Livro livro) {
    if (livro.isDisponivel()) {
        livro.marcarComoEmprestado(); 
        usuario.adicionarLivroNaLista(livro); 
        System.out.println("Sucesso!");
    } else {
        System.out.println("Livro indisponível.");
    }
}
    public void devolverLivro(Usuario usuario, Livro livro) {
    if (usuario.getLivrosEmprestados().contains(livro)) {
        livro.setDisponivel(true);
        usuario.removerLivroDaLista(livro);
        System.out.println("Livro '" + livro.getTitulo() + "' devolvido com sucesso!");
    } else {
        System.out.println("Este usuário não possui este livro para devolver.");
    }
}


}
