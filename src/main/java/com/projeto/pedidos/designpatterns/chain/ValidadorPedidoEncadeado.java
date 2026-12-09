package com.projeto.pedidos.designpatterns.chain;

import com.projeto.pedidos.dto.PedidoRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Chain of Responsibility: encadeia os validadores de pedido.
 * Expõe um único bean ValidadorPedido delegando para a cadeia montada.
 */
@Primary
@Component
public class ValidadorPedidoEncadeado extends ValidadorPedido {

    private ValidadorPedido primeiro;

    @Autowired
    public ValidadorPedidoEncadeado(List<ValidadorPedido> validadores) {
        if (validadores.isEmpty()) {
            this.primeiro = null;
            return;
        }
        ValidadorPedido atual = validadores.get(0);
        this.primeiro = atual;
        for (int i = 1; i < validadores.size(); i++) {
            atual = atual.setProximo(validadores.get(i));
        }
    }

    @Override
    public void validar(PedidoRequest pedidoRequest) {
        if (primeiro != null) {
            primeiro.validar(pedidoRequest);
        }
    }
}
