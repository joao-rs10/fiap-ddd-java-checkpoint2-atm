package br.com.fiapbank.model;

/**
 * Define os tipos permitidos de movimentação.
 * Isso evita que alguém escreva "SAKE" ou "DEPOSITO" com erro de digitação.
 */

public enum TipoMovimentacao {
    DEPOSITO,
    SAQUE,
    TAXA,
    RENDIMENTO;
}