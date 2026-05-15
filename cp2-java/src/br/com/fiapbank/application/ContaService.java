package br.com.fiapbank.application;

import br.com.fiapbank.model.Conta;
import br.com.fiapbank.model.Dinheiro;
import br.com.fiapbank.model.Movimentacao;
import java.util.List;

/**
 * Esta classe orquestra as operações bancárias.
 * Ela não sabe "como" o saldo é calculado, ela apenas pede para a Conta executar.
 */

public class ContaService {

    private final Conta conta;

    public ContaService(Conta conta) {
        this.conta = conta;
    }

    public void realizarSaque(Dinheiro valor) {
        try {
            this.conta.realizarSaque(valor);
            System.out.println("Saque realizado com sucesso!");
        } catch (RuntimeException e) {
            System.out.println("Erro na operação: " + e.getMessage());
        }
    }

    public void realizarDeposito(Dinheiro valor) {
        this.conta.realizarDeposito(valor);
        System.out.println("Depósito processado com sucesso!");
    }

    public Dinheiro obterSaldo() {
        return this.conta.getSaldo();
    }

    public List<Movimentacao> obterHistorico() {
        return this.conta.getMovimentacoes();
    }

    public String obterNomeCliente() {
        return this.conta.getCliente().getNomeCompleto();
    }


    public Conta obterConta() {
        return this.conta;
    }
}