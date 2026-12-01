package herois;

/** Demonstra a criação dos objetos e a chamada dos métodos dos heróis. */
public class Main {
    public static void main(String[] args) {
        Heroi guerreiro = new Heroi("Arthur", "Guerreiro", 100, 30);
        Heroi mago = new Heroi("Merlin", "Mago", 80, 50);
        Heroi arqueiro = new Heroi("Robin", "Arqueiro", 90, 40);

        System.out.println("=== HERÓIS DO JOGO ===");
        guerreiro.exibirDados();
        mago.exibirDados();
        arqueiro.exibirDados();

        System.out.println("=== DEMONSTRAÇÃO DOS ATAQUES ===");
        guerreiro.atacar(mago);
        mago.atacar(guerreiro);
        arqueiro.atacar(mago);

        System.out.println("\n=== SITUAÇÃO APÓS OS ATAQUES ===");
        guerreiro.exibirDados();
        mago.exibirDados();
        arqueiro.exibirDados();
        System.out.println("Demonstração finalizada.");
    }
}
