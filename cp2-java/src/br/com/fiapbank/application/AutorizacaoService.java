package br.com.fiapbank.application;

import br.com.fiapbank.model.Conta;

/**
 * Serviço focado exclusivamente na segurança do acesso.
 */

public class AutorizacaoService {

    public Boolean validarAcesso(Conta conta, String senhaDigitada) {
        if (conta.getContaAcesso().validarSenha(senhaDigitada)) {
            System.out.println("Acesso liberado! Bem-vindo(a).");
            return true;
        } else {
            if (conta.getContaAcesso().isBloqueado()) {
                System.out.println("CONTA BLOQUEADA por excesso de tentativas.");
            } else {
                System.out.println("Senha incorreta. Tente novamente.");
            }
            return false;
        }
    }
}