package com.projeto.pedidos.designpatterns.chain;

import com.projeto.pedidos.dto.PedidoRequest;

/**
 * Chain of Responsibility: validação das etapas de um pedido.
 * Cada validador trata uma regra e encaminha para o próximo da cadeia.
 */
public abstract class ValidadorPedido {

    protected ValidadorPedido proximo;

    public ValidadorPedido setProximo(ValidadorPedido proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public abstract void validar(PedidoRequest request);
}
