package com.projeto.pedidos.factory;

import com.projeto.pedidos.strategy.PagamentoStrategy;
import com.projeto.pedidos.strategy.PixPagamento;
import com.projeto.pedidos.strategy.CartaoPagamento;

public class PagamentoFactory {

    public static PagamentoStrategy criarPagamento(
            String tipoPagamento) {

        if (tipoPagamento.equalsIgnoreCase("PIX")) {
            return new PixPagamento();
        }

        if (tipoPagamento.equalsIgnoreCase("CARTAO")) {
            return new CartaoPagamento();
        }

        throw new IllegalArgumentException(
            "Forma de pagamento inválida!"
        );
    }
}