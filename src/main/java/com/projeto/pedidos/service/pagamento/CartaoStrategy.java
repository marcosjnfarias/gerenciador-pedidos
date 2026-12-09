package com.projeto.pedidos.service.pagamento;

import org.springframework.stereotype.Component;

/**
 * Strategy: pagamento via Cartão de Crédito.
 */
@Component("CARTAO")
public class CartaoStrategy implements PagamentoStrategy {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento de R$ " + valor + " realizado via Cartão de Crédito.");
    }
}
