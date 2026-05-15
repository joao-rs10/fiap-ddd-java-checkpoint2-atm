package br.com.fiapbank.application;

import br.com.fiapbank.model.Cliente;
import br.com.fiapbank.model.Conta;
import br.com.fiapbank.model.ContaAcesso;
import br.com.fiapbank.model.Dinheiro;
import br.com.fiapbank.presentation.TerminalBancarioController;
import java.math.BigDecimal;

/**
 * Classe de entrada que inicializa o ecossistema do FIAP Bank.
 * Aqui conectamos todas as camadas conforme as restrições arquiteturais.
 */

public class Main {

    public static void main(String[] args) {
        // 1. Criando o Domínio
        Cliente cliente = new Cliente("João Vitor Reis Silva");
        ContaAcesso acesso = new ContaAcesso("1234");
        Dinheiro saldoInicial = new Dinheiro(new BigDecimal("1000.00"));

        // 2. Factory
        Conta factoryConta = ContaFactory.getInstance().criarContaCorrente(cliente, acesso, saldoInicial);

        // 3. Services
        ContaService contaService = new ContaService(factoryConta);
        AutorizacaoService autorizacaoService = new AutorizacaoService();

        // 4. Controller
        TerminalBancarioController atm = new TerminalBancarioController(contaService, autorizacaoService);

        // 5. Iniciar Interface
        atm.iniciarFluxoSeguro();
    }
}