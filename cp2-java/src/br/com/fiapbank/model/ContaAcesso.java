package br.com.fiapbank.model;

import java.util.Objects;

public class ContaAcesso {
    public static final Integer MAXIMO_TENTATIVAS = 3;

    private String senha;
    private Integer tentativas;
    private Boolean bloqueado;

    public ContaAcesso(String senha) {
        this.senha = senha;
        this.tentativas = 0;
        this.bloqueado = false;
    }

    public Boolean validarSenha(String senhaDigitada) {
        if (this.bloqueado) return false;

        if (this.senha.equals(senhaDigitada)) {
            resetarTentativas();
            return true;
        } else {
            incrementarTentativa();
            return false;
        }
    }

    private void incrementarTentativa() {
        this.tentativas++;
        if (this.tentativas >= MAXIMO_TENTATIVAS) {
            this.bloqueado = true;
        }
    }

    public void resetarTentativas() {
        this.tentativas = 0;
    }

    public Boolean isBloqueado() {
        return bloqueado;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ContaAcesso that = (ContaAcesso) o;
        return Objects.equals(senha, that.senha) && Objects.equals(bloqueado, that.bloqueado);
    }

    @Override
    public int hashCode() {
        return Objects.hash(senha, bloqueado);
    }
}