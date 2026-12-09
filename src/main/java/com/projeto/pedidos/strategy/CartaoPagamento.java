package com.projeto.pedidos.strategy;

public class CartaoPagamento implements PagamentoStrategy {

    @Override
    public void pagar(double valor) {

        System.out.println(
            "Pagamento de R$ " + valor +
            " realizado via Cartão de Crédito."
        );

    }
}