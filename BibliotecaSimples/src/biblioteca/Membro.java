package biblioteca;

/** Representa o membro da biblioteca com identificação única. */
public class Membro {
    private final int id;
    private final String nome;

    public Membro(int id, String nome) {
        if (id <= 0 || nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Preencha corretamente os dados do membro.");
        }
        this.id = id;
        this.nome = nome.trim();
    }

    public int getId() { return id; }
    public String getNome() { return nome; }

    @Override
    public String toString() { return id + " - " + nome; }
}
