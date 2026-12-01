package biblioteca;

/** Relaciona um membro e um livro e controla a devolução. */
public class Emprestimo {
    private final int id;
    private final Livro livro;
    private final Membro membro;
    private boolean ativo;

    public Emprestimo(int id, Livro livro, Membro membro) {
        if (id <= 0 || livro == null || membro == null) {
            throw new IllegalArgumentException("Informe um livro e um membro válidos.");
        }
        livro.emprestar();
        this.id = id;
        this.livro = livro;
        this.membro = membro;
        this.ativo = true;
    }

    public int getId() { return id; }
    public boolean isAtivo() { return ativo; }

    public void devolver() {
        if (!ativo) { throw new IllegalStateException("Este empréstimo já foi devolvido."); }
        livro.devolver();
        ativo = false;
    }

    @Override
    public String toString() {
        return id + " - Livro: " + livro.getTitulo() + " | Membro: " + membro.getNome() + " | " + (ativo ? "Ativo" : "Devolvido");
    }
}
