package com.projeto.pedidos.service.pagamento;

/**
 * Strategy: diferentes formas de pagamento.
 * Define o contrato para algoritmos de pagamento intercambiáveis.
 */
public interface PagamentoStrategy {

    void pagar(double valor);
}
