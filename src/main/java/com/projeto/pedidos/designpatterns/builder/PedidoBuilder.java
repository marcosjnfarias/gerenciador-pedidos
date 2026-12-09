package com.projeto.pedidos.designpatterns.builder;

import com.projeto.pedidos.model.ItemPedido;
import com.projeto.pedidos.model.Pedido;
import com.projeto.pedidos.model.Produto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Builder: construção de pedidos de forma fluida e legível.
 */
public class PedidoBuilder {

    private final Pedido pedido = new Pedido();

    public PedidoBuilder cliente(Long clienteId) {
        // O cliente é associado pelo service; aqui apenas registramos o id
        return this;
    }

    public PedidoBuilder adicionarItem(Produto produto, Integer quantidade) {
        ItemPedido item = new ItemPedido(produto, quantidade, produto.getPreco());
        pedido.getItens().add(item);
        return this;
    }

    public PedidoBuilder formaPagamento(String formaPagamento) {
        pedido.setFormaPagamento(formaPagamento);
        return this;
    }

    public Pedido build() {
        pedido.calcularValorTotal();
        return pedido;
    }

    public List<ItemPedido> getItens() {
        return new ArrayList<>(pedido.getItens());
    }
}
