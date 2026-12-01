package banco;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Conta de estudo, mantida somente na memória durante a execução. */
public class ContaBancaria {
    private final String banco;
    private final String agencia;
    private final String tipo;
    private BigDecimal saldo = new BigDecimal("0.00");
    private boolean ativa = true;

    public ContaBancaria(String banco, String agencia, String tipo) {
        this.banco = validarTexto(banco, "Banco");
        this.agencia = validarTexto(agencia, "Agência");
        this.tipo = validarTexto(tipo, "Tipo");
        if (!tipo.equals("Corrente") && !tipo.equals("Poupança")) {
            throw new IllegalArgumentException("Tipo de conta inválido.");
        }
    }

    private static String validarTexto(String texto, String campo) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " deve ser preenchido.");
        }
        return texto.trim();
    }

    private void verificarAtiva() {
        if (!ativa) {
            throw new IllegalStateException("A conta já está encerrada.");
        }
    }

    /** BigDecimal evita os erros de arredondamento de valores monetários em double. */
    private BigDecimal validarValor(BigDecimal valor) {
        if (valor == null || valor.signum() <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero.");
        }
        try {
            return valor.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Use no máximo duas casas decimais.");
        }
    }

    public void creditar(BigDecimal valor) {
        verificarAtiva();
        saldo = saldo.add(validarValor(valor));
    }

    public void debitar(BigDecimal valor) {
        verificarAtiva();
        BigDecimal quantia = validarValor(valor);
        if (quantia.compareTo(saldo) > 0) {
            throw new IllegalArgumentException("Saldo insuficiente. Débito não realizado.");
        }
        saldo = saldo.subtract(quantia);
    }

    public BigDecimal consultarSaldo() {
        verificarAtiva();
        return saldo;
    }

    /** Exige saldo zerado para preservar o dinheiro antes do encerramento. */
    public void encerrar() {
        verificarAtiva();
        if (saldo.signum() != 0) {
            throw new IllegalStateException("Debite todo o saldo antes de encerrar a conta.");
        }
        ativa = false;
    }

    public boolean isAtiva() { return ativa; }
    public String getBanco() { return banco; }
    public String getAgencia() { return agencia; }
    public String getTipo() { return tipo; }
}
