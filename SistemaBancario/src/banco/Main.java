package banco;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final NumberFormat MOEDA = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in, "UTF-8")) {
            Entrada entrada = new Entrada(scanner);
            System.out.println("=== SISTEMA BANCÁRIO SIMPLES ===");
            System.out.println("Criação da conta");
            String banco = entrada.lerTexto("Banco: ");
            String agencia = entrada.lerTexto("Agência: ");
            System.out.println("Tipo: 1 - Corrente | 2 - Poupança");
            int tipo = entrada.lerOpcao("Escolha o tipo: ", 1, 2);
            ContaBancaria conta = new ContaBancaria(banco, agencia, tipo == 1 ? "Corrente" : "Poupança");
            System.out.println("Conta criada com sucesso! Saldo inicial: " + MOEDA.format(conta.consultarSaldo()));

            while (conta.isAtiva()) {
                System.out.println("\n=== MENU DA CONTA ===");
                System.out.println("1 - Creditar");
                System.out.println("2 - Debitar");
                System.out.println("3 - Consultar saldo");
                System.out.println("4 - Consultar dados da conta");
                System.out.println("5 - Encerrar conta");
                int opcao = entrada.lerOpcao("Opção: ", 1, 5);

                try {
                    switch (opcao) {
                        case 1:
                            BigDecimal credito = entrada.lerValor("Valor do crédito: R$ ");
                            conta.creditar(credito);
                            System.out.println("Crédito realizado! Saldo: " + MOEDA.format(conta.consultarSaldo()));
                            break;
                        case 2:
                            BigDecimal debito = entrada.lerValor("Valor do débito: R$ ");
                            conta.debitar(debito);
                            System.out.println("Débito realizado! Saldo: " + MOEDA.format(conta.consultarSaldo()));
                            break;
                        case 3:
                            System.out.println("Saldo atual: " + MOEDA.format(conta.consultarSaldo()));
                            break;
                        case 4:
                            System.out.println("Banco: " + conta.getBanco());
                            System.out.println("Agência: " + conta.getAgencia());
                            System.out.println("Tipo: " + conta.getTipo());
                            break;
                        case 5:
                            conta.encerrar();
                            System.out.println("Conta encerrada com sucesso. Programa finalizado.");
                            break;
                        default:
                            throw new IllegalArgumentException("Opção inválida.");
                    }
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Operação não realizada: " + e.getMessage());
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada interrompida: o terminal não forneceu mais dados.");
        }
    }
}
