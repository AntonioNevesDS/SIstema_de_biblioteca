public class Main {
    
    public static void main(String[] args) {
        
        Biblioteca minhBiblioteca = new Biblioteca();

        //livros de teste
        Livro l1 = new Livro("Eu,Robô", "Isaac Asimov", "8576572001");
        Livro l2 = new Livro("Ayrton senna: uma lenda a toda velocidade", "Christopher Hilton", "8526013718");

        Usuario aluno = new Usuario("Antonio", 1704);

        minhBiblioteca.cadastrarLivro(l1);
        minhBiblioteca.cadastrarLivro(l2);
        
        System.out.println("teste");

        minhBiblioteca.emprestarLivro(aluno, l2);
        
        //tenta emprestar o mesmo livro e dá erro
        minhBiblioteca.emprestarLivro(aluno, l2);

        //devolve o livro
        minhBiblioteca.devolverLivro(aluno, l2);
    }
}
