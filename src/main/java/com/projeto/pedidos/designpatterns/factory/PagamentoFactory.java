package com.projeto.pedidos.designpatterns.factory;

import com.projeto.pedidos.service.pagamento.CartaoStrategy;
import com.projeto.pedidos.service.pagamento.PixStrategy;
import com.projeto.pedidos.service.pagamento.PagamentoStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Factory Method: criação de objetos de pagamento.
 * Encapsula a instância das estratégias de pagamento.
 */
@Component
public class PagamentoFactory {

    private final PixStrategy pixStrategy;
    private final CartaoStrategy cartaoStrategy;

    @Autowired
    public PagamentoFactory(PixStrategy pixStrategy, CartaoStrategy cartaoStrategy) {
        this.pixStrategy = pixStrategy;
        this.cartaoStrategy = cartaoStrategy;
    }

    public PagamentoStrategy criarPagamento(String tipo) {
        if ("PIX".equalsIgnoreCase(tipo)) {
            return pixStrategy;
        }
        if ("CARTAO".equalsIgnoreCase(tipo)) {
            return cartaoStrategy;
        }
        throw new IllegalArgumentException("Forma de pagamento inválida: " + tipo);
    }
}
