package com.projeto.pedidos.service.pagamento;

import org.springframework.stereotype.Component;

/**
 * Strategy: pagamento via PIX.
 */
@Component("PIX")
public class PixStrategy implements PagamentoStrategy {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento de R$ " + valor + " realizado via PIX.");
    }
}
