package com.projeto.pedidos.designpatterns.facade;

import com.projeto.pedidos.dto.PedidoRequest;
import com.projeto.pedidos.dto.PedidoResponse;
import com.projeto.pedidos.service.PedidoService;
import org.springframework.stereotype.Component;

/**
 * Facade: simplificação do processo de finalização da compra.
 * Esconde a complexidade de validação, cálculo, pagamento e persistência por trás de um único ponto de entrada.
 */
@Component
public class CompraFacade {

    private final PedidoService pedidoService;

    public CompraFacade(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    public PedidoResponse finalizarCompra(PedidoRequest request) {
        return pedidoService.criarPedido(request);
    }
}
