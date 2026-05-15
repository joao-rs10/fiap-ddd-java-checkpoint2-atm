package br.com.fiapbank.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe abstrata que serve de molde para todas as contas do FIAP Bank.
 * Implementa o Template Method para o fluxo de saque.
 */

public abstract class Conta extends BaseEntity {
    protected Cliente cliente;
    protected ContaAcesso contaAcesso;
    protected Dinheiro saldo;
    protected List<Movimentacao> movimentacoes;

    public Conta(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        super();
        this.cliente = cliente;
        this.contaAcesso = contaAcesso;
        this.saldo = saldoInicial;
        this.movimentacoes = new ArrayList<>();
    }

    public final void realizarSaque(Dinheiro valor) {
        if (this.saldo.isMaiorOuIgual(valor)) {
            this.saldo = this.saldo.subtrair(valor);
            registrarMovimentacao(TipoMovimentacao.SAQUE, valor);
            aplicarRegraDeTaxa();
        } else {
            throw new RuntimeException("Saldo insuficiente para completar o saque.");
        }
    }

    public void realizarDeposito(Dinheiro valor) {
        if (valor.getValor().signum() > 0) {
            this.saldo = this.saldo.somar(valor);
            registrarMovimentacao(TipoMovimentacao.DEPOSITO, valor);
        }
    }

    protected abstract void aplicarRegraDeTaxa();

    protected void registrarMovimentacao(TipoMovimentacao tipo, Dinheiro valor) {
        this.movimentacoes.add(new Movimentacao(tipo, valor));
    }

    public Cliente getCliente() { return cliente; }
    public ContaAcesso getContaAcesso() { return contaAcesso; }
    public Dinheiro getSaldo() { return saldo; }
    public List<Movimentacao> getMovimentacoes() { return movimentacoes; }
}