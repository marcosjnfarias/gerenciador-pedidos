package com.projeto.pedidos.designpatterns.observer;

import org.springframework.stereotype.Component;

/**
 * Observer: implementação concreta que envia notificações (simulação).
 */
@Component
public class EmailPedidoObserver implements PedidoStatusObserver {

    @Override
    public void atualizar(Long pedidoId, String novoStatus) {
        System.out.println("[Notificação] Pedido #" + pedidoId + " mudou para o status: " + novoStatus);
    }
}
