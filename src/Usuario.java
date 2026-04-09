public class Usuario {
    private String nome;
    private Livro LivroAlugado;

    public Usuario(String nome) {
        this.nome = nome;
        this.LivroAlugado = null;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Livro getLivroAlugado() {
        return LivroAlugado;
    }

    public void setLivroAlugado(Livro livroAlugado) {
        LivroAlugado = livroAlugado;
    }

    public void alugarLivro(Livro livro) {
        if (livro.isDisponivel()) {
            LivroAlugado = livro;
            livro.setDisponivel(false);
            System.out.println(nome + " alugou o livro: " + livro.getTitulo());
        } else {
            System.out.println("O livro " + livro.getTitulo() + " não está disponível.");
        }
    }

    public void devolverLivro() {
        if (LivroAlugado != null) {
            LivroAlugado.setDisponivel(true);
            System.out.println(nome + " devolveu o livro: " + LivroAlugado.getTitulo());
            LivroAlugado = null;
        } else {
            System.out.println(nome + " não tem nenhum livro para devolver.");
        }
    }
}