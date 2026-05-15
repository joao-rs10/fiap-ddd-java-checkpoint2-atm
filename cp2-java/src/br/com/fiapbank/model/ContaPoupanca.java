package br.com.fiapbank.model;

import java.math.BigDecimal;

/**
 * Aqui não cobramos taxa de saque, pois o foco é o rendimento.
 */

public class ContaPoupanca extends Conta {

    public ContaPoupanca(Cliente cliente, ContaAcesso acesso, Dinheiro saldo) {
        super(cliente, acesso, saldo);
    }

    @Override
    protected void aplicarRegraDeTaxa() {
        // Poupança é isenta de taxa de saque
    }

    public void renderJuros(Double taxaRendimento) {
        BigDecimal fator = BigDecimal.valueOf(taxaRendimento);
        Dinheiro rendimento = new Dinheiro(this.saldo.getValor().multiply(fator));

        this.saldo = this.saldo.somar(rendimento);
        registrarMovimentacao(TipoMovimentacao.RENDIMENTO, rendimento);
    }
}
