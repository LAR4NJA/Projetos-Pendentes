package biblioteca;

/** Entidade que guarda os dados e a disponibilidade do livro. */
public class Livro {
    private final int id;
    private final String titulo;
    private final String autor;
    private boolean disponivel = true;

    public Livro(int id, String titulo, String autor) {
        if (id <= 0 || titulo == null || titulo.trim().isEmpty() || autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("Preencha corretamente os dados do livro.");
        }
        this.id = id;
        this.titulo = titulo.trim();
        this.autor = autor.trim();
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public boolean isDisponivel() { return disponivel; }

    public void emprestar() {
        if (!disponivel) { throw new IllegalStateException("Este livro já está emprestado."); }
        disponivel = false;
    }

    public void devolver() {
        if (disponivel) { throw new IllegalStateException("Este livro não está emprestado."); }
        disponivel = true;
    }

    @Override
    public String toString() {
        return id + " - " + titulo + " | Autor: " + autor + " | " + (disponivel ? "Disponível" : "Emprestado");
    }
}
