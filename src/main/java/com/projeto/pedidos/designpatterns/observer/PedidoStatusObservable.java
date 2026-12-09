package com.projeto.pedidos.designpatterns.observer;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Observer: notificação de mudanças no status do pedido.
 * Permite que vários ouvintes reajam a alterações de status sem acoplamento direto.
 */
@Component
public class PedidoStatusObservable {

    private final List<PedidoStatusObserver> observadores = new ArrayList<>();

    public void adicionarObservador(PedidoStatusObserver observador) {
        observadores.add(observador);
    }

    public void removerObservador(PedidoStatusObserver observador) {
        observadores.remove(observador);
    }

    public void notificar(Long pedidoId, String novoStatus) {
        for (PedidoStatusObserver o : observadores) {
            o.atualizar(pedidoId, novoStatus);
        }
    }
}
