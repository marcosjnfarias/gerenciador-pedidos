package com.projeto.pedidos.designpatterns.chain;

import com.projeto.pedidos.dto.PedidoRequest;
import org.springframework.stereotype.Component;

/**
 * Chain: valida se o pedido possui itens.
 */
@Component
public class ValidadorItens extends ValidadorPedido {

    @Override
    public void validar(PedidoRequest request) {
        if (request.getItens() == null || request.getItens().isEmpty()) {
            throw new IllegalArgumentException("O pedido deve conter pelo menos um item.");
        }
        if (proximo != null) {
            proximo.validar(request);
        }
    }
}
