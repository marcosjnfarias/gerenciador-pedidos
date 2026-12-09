package com.projeto.pedidos.teste;

import com.projeto.pedidos.factory.PagamentoFactory;
import com.projeto.pedidos.strategy.PagamentoStrategy;

public class TestePagamento {

    public static void main(String[] args) {

        PagamentoStrategy pagamento =
                PagamentoFactory.criarPagamento("PIX");

        pagamento.pagar(150.00);

        PagamentoStrategy pagamentoCartao =
                PagamentoFactory.criarPagamento("CARTAO");

        pagamentoCartao.pagar(250.00);
    }
}