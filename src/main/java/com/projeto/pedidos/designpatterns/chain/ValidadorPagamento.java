package com.projeto.pedidos.designpatterns.chain;

import com.projeto.pedidos.dto.PedidoRequest;
import org.springframework.stereotype.Component;

/**
 * Chain: valida a forma de pagamento informada.
 */
@Component
public class ValidadorPagamento extends ValidadorPedido {

    @Override
    public void validar(PedidoRequest request) {
        String forma = request.getFormaPagamento();
        if (forma == null || (!"PIX".equalsIgnoreCase(forma) && !"CARTAO".equalsIgnoreCase(forma))) {
            throw new IllegalArgumentException("Forma de pagamento inválida. Use PIX ou CARTAO.");
        }
        if (proximo != null) {
            proximo.validar(request);
        }
    }
}
