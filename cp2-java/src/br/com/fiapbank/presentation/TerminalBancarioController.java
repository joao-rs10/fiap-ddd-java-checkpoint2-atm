package br.com.fiapbank.presentation;

import br.com.fiapbank.application.AutorizacaoService;
import br.com.fiapbank.application.ContaService;
import br.com.fiapbank.model.Dinheiro;
import br.com.fiapbank.model.Movimentacao;
import java.math.BigDecimal;
import java.util.Scanner;

/**
 * Camada de Apresentação: Única responsável por interagir com o utilizador.
 * Aqui é o lugar oficial do Scanner e dos System.out.
 */

public class TerminalBancarioController {

    private final ContaService contaService;
    private final AutorizacaoService autorizacaoService;
    private final Scanner leitor;

    public TerminalBancarioController(ContaService contaService, AutorizacaoService autorizacaoService) {
        this.contaService = contaService;
        this.autorizacaoService = autorizacaoService;
        this.leitor = new Scanner(System.in);
    }

    public void iniciarFluxoSeguro() {
        Boolean autenticado = false;
        System.out.println("=== FIAP BANK ATM - VERSÃO BETA ===");

        while (!autenticado) {
            System.out.print("Informe a sua senha de acesso: ");
            String senhaDigitada = leitor.nextLine();

            autenticado = autorizacaoService.validarAcesso(contaService.obterConta(), senhaDigitada);

            if (!autenticado && contaService.obterConta().getContaAcesso().isBloqueado()) {
                System.out.println("Acesso encerrado. Por favor, contacte o seu gerente.");
                break;
            }
        }

        if (autenticado) {
            exibirMenuPrincipal();
        }
        leitor.close();
    }

    public void exibirMenuPrincipal() {
        Integer opcao = 0;

        do {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("[1] Consultar Saldo");
            System.out.println("[2] Fazer Depósito");
            System.out.println("[3] Realizar Saque");
            System.out.println("[4] Histórico de Movimentações");
            System.out.println("[5] Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(leitor.nextLine());
                processarOpcao(opcao);
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite apenas números correspondentes às opções.");
            }
        } while (!opcao.equals(5));
    }

    private void processarOpcao(Integer opcao) {
        switch (opcao) {
            case 1 -> exibirSaldo();
            case 2 -> realizarDeposito();
            case 3 -> realizarSaque();
            case 4 -> exibirMovimentacoes();
            case 5 -> System.out.println("Sessão encerrada com sucesso. Volte sempre!");
            default -> System.out.println("Opção inválida. Tente novamente.");
        }
    }

    private void exibirSaldo() {
        System.out.println("\nOlá, " + contaService.obterNomeCliente());
        System.out.println("Saldo Disponível: R$ " + contaService.obterSaldo().getValor());
    }

    private void realizarDeposito() {
        System.out.print("Digite o valor para depósito: R$ ");
        BigDecimal valor = new BigDecimal(leitor.nextLine());
        contaService.realizarDeposito(new Dinheiro(valor));
    }

    private void realizarSaque() {
        System.out.print("Digite o valor para saque: R$ ");
        BigDecimal valor = new BigDecimal(leitor.nextLine());
        contaService.realizarSaque(new Dinheiro(valor));
    }

    private void exibirMovimentacoes() {
        System.out.println("\n--- HISTÓRICO DE MOVIMENTAÇÕES ---");
        for (Movimentacao m : contaService.obterHistorico()) {
            System.out.printf("[%s] %s: R$ %s%n",
                    m.getDataHora().toLocalTime(),
                    m.getTipo(),
                    m.getValor().getValor());
        }
    }
}