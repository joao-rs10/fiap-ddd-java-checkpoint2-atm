package br.com.fiapbank.model;

import java.math.BigDecimal;

public class ContaCorrente extends Conta {
    private final Dinheiro TAXA_SAQUE = new Dinheiro(new BigDecimal("2.50"));

    public ContaCorrente(Cliente cliente, ContaAcesso acesso, Dinheiro saldo) {
        super(cliente, acesso, saldo);
    }

    @Override
    protected void aplicarRegraDeTaxa() {
        this.saldo = this.saldo.subtrair(TAXA_SAQUE);
        registrarMovimentacao(TipoMovimentacao.TAXA, TAXA_SAQUE);
    }
}