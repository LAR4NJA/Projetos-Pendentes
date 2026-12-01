package biblioteca;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Menu de terminal; os registros permanecem na memória enquanto o programa está aberto. */
public class Main {
    private static final List<Livro> LIVROS = new ArrayList<>();
    private static final List<Membro> MEMBROS = new ArrayList<>();
    private static final List<Emprestimo> EMPRESTIMOS = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=== BIBLIOTECA SIMPLES ===");
        try (Scanner entrada = new Scanner(System.in, "UTF-8")) {
            boolean executando = true;
            while (executando) {
                System.out.println("\n1 - Cadastrar livro\n2 - Listar livros\n3 - Cadastrar membro\n4 - Listar membros");
                System.out.println("5 - Emprestar livro\n6 - Devolver livro\n7 - Listar empréstimos\n0 - Sair");
                try {
                    int opcao = lerInteiro(entrada, "Opção: ");
                    switch (opcao) {
                        case 1:
                            String titulo = lerTexto(entrada, "Título: ");
                            String autor = lerTexto(entrada, "Autor: ");
                            Livro livro = new Livro(LIVROS.size() + 1, titulo, autor);
                            LIVROS.add(livro);
                            System.out.println("Livro cadastrado! ID: " + livro.getId());
                            break;
                        case 2:
                            listar(LIVROS);
                            break;
                        case 3:
                            Membro membro = new Membro(MEMBROS.size() + 1, lerTexto(entrada, "Nome do membro: "));
                            MEMBROS.add(membro);
                            System.out.println("Membro cadastrado! ID: " + membro.getId());
                            break;
                        case 4:
                            listar(MEMBROS);
                            break;
                        case 5:
                            int idLivro = lerInteiro(entrada, "ID do livro: ");
                            int idMembro = lerInteiro(entrada, "ID do membro: ");
                            Emprestimo emprestimo = new Emprestimo(EMPRESTIMOS.size() + 1, buscarLivro(idLivro), buscarMembro(idMembro));
                            EMPRESTIMOS.add(emprestimo);
                            System.out.println("Empréstimo realizado! ID: " + emprestimo.getId());
                            break;
                        case 6:
                            int id = lerInteiro(entrada, "ID do empréstimo: ");
                            buscarEmprestimo(id).devolver();
                            System.out.println("Devolução realizada com sucesso!");
                            break;
                        case 7:
                            listar(EMPRESTIMOS);
                            break;
                        case 0:
                            executando = false;
                            System.out.println("Biblioteca finalizada.");
                            break;
                        default:
                            System.out.println("Opção inválida. Escolha de 0 a 7.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida. Digite um número inteiro.");
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Operação não realizada: " + e.getMessage());
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada interrompida: o terminal não forneceu mais dados.");
        }
    }

    private static String lerTexto(Scanner entrada, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String valor = entrada.nextLine().trim();
            if (!valor.isEmpty()) { return valor; }
            System.out.println("O campo não pode ficar vazio.");
        }
    }

    private static int lerInteiro(Scanner entrada, String mensagem) {
        return Integer.parseInt(lerTexto(entrada, mensagem));
    }

    private static Livro buscarLivro(int id) {
        for (Livro livro : LIVROS) { if (livro.getId() == id) { return livro; } }
        throw new IllegalArgumentException("Livro não encontrado.");
    }

    private static Membro buscarMembro(int id) {
        for (Membro membro : MEMBROS) { if (membro.getId() == id) { return membro; } }
        throw new IllegalArgumentException("Membro não encontrado.");
    }

    private static Emprestimo buscarEmprestimo(int id) {
        for (Emprestimo emprestimo : EMPRESTIMOS) { if (emprestimo.getId() == id) { return emprestimo; } }
        throw new IllegalArgumentException("Empréstimo não encontrado.");
    }

    private static void listar(List<?> registros) {
        if (registros.isEmpty()) { System.out.println("Nenhum registro cadastrado."); }
        for (Object registro : registros) { System.out.println(registro); }
    }
}
