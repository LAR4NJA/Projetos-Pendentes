package banco;

import java.math.BigDecimal;
import java.util.Scanner;

/** Lê linhas completas para evitar problemas entre nextInt e nextLine. */
public class Entrada {
    private final Scanner scanner;

    public Entrada(Scanner scanner) {
        this.scanner = scanner;
    }

    public String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("O campo não pode ficar vazio.");
        }
    }

    public int lerOpcao(String mensagem, int minimo, int maximo) {
        while (true) {
            try {
                int opcao = Integer.parseInt(lerTexto(mensagem));
                if (opcao < minimo || opcao > maximo) {
                    throw new IllegalArgumentException("Escolha uma opção de " + minimo + " a " + maximo + ".");
                }
                return opcao;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public BigDecimal lerValor(String mensagem) {
        while (true) {
            try {
                String texto = lerTexto(mensagem);
                if (!texto.matches("[0-9]+([.,][0-9]{1,2})?")) {
                    throw new IllegalArgumentException("Digite um valor positivo, sem separador de milhar, com até duas casas decimais.");
                }
                BigDecimal valor = new BigDecimal(texto.replace(',', '.'));
                if (valor.signum() <= 0) {
                    throw new IllegalArgumentException("O valor deve ser maior que zero.");
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Exemplo: 100,50.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
