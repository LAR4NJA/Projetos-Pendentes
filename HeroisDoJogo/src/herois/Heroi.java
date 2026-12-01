package herois;

/** Representa um herói e protege seus atributos usando encapsulamento. */
public class Heroi {
    private final String nome;
    private final String classe;
    private int vida;
    private final int ataque;

    public Heroi(String nome, String classe, int vida, int ataque) {
        if (nome == null || nome.trim().isEmpty() || classe == null || classe.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome e classe devem ser preenchidos.");
        }
        if (vida <= 0 || ataque <= 0) {
            throw new IllegalArgumentException("Vida e ataque devem ser maiores que zero.");
        }
        this.nome = nome.trim();
        this.classe = classe.trim();
        this.vida = vida;
        this.ataque = ataque;
    }

    public String getNome() { return nome; }
    public String getClasse() { return classe; }
    public int getVida() { return vida; }
    public int getAtaque() { return ataque; }
    public boolean estaVivo() { return vida > 0; }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Classe: " + classe);
        System.out.println("Vida: " + vida);
        System.out.println("Ataque: " + ataque);
        System.out.println();
    }

    /** O dano nunca deixa a vida negativa. */
    public void receberDano(int dano) {
        if (dano < 0) {
            throw new IllegalArgumentException("O dano não pode ser negativo.");
        }
        vida = Math.max(0, vida - dano);
    }

    public void atacar(Heroi alvo) {
        if (alvo == null || alvo == this) {
            throw new IllegalArgumentException("Escolha outro herói como alvo.");
        }
        if (!estaVivo() || !alvo.estaVivo()) {
            throw new IllegalStateException("Apenas heróis vivos podem participar de um ataque.");
        }
        alvo.receberDano(ataque);
        System.out.println(nome + " atacou " + alvo.getNome() + " e causou " + ataque + " de dano!");
    }
}
