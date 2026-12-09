package com.projeto.pedidos.designpatterns.observer;

/**
 * Observer: contrato dos ouvintes de mudança de status de pedido.
 */
@FunctionalInterface
public interface PedidoStatusObserver {

    void atualizar(Long pedidoId, String novoStatus);
}
