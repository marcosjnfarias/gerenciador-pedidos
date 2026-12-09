package com.projeto.pedidos.service;

import com.projeto.pedidos.designpatterns.builder.PedidoBuilder;
import com.projeto.pedidos.designpatterns.chain.ValidadorPedido;
import com.projeto.pedidos.designpatterns.factory.PagamentoFactory;
import com.projeto.pedidos.designpatterns.observer.PedidoStatusObservable;
import com.projeto.pedidos.designpatterns.singleton.MetricasSistema;
import com.projeto.pedidos.dto.ItemPedidoRequest;
import com.projeto.pedidos.dto.ItemPedidoResponse;
import com.projeto.pedidos.dto.PedidoRequest;
import com.projeto.pedidos.dto.PedidoResponse;
import com.projeto.pedidos.model.ItemPedido;
import com.projeto.pedidos.model.Pedido;
import com.projeto.pedidos.model.Produto;

import java.math.BigDecimal;
import com.projeto.pedidos.repository.ClienteRepository;
import com.projeto.pedidos.repository.PedidoRepository;
import com.projeto.pedidos.repository.ProdutoRepository;
import com.projeto.pedidos.service.pagamento.PagamentoStrategy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;
    private final PagamentoFactory pagamentoFactory;
    private final ValidadorPedido validadorPedido;
    private final PedidoStatusObservable statusObservable;
    private final MetricasSistema metricas;

    public PedidoService(PedidoRepository pedidoRepository,
                         ClienteRepository clienteRepository,
                         ProdutoRepository produtoRepository,
                         PagamentoFactory pagamentoFactory,
                         ValidadorPedido validadorPedido,
                         PedidoStatusObservable statusObservable,
                         MetricasSistema metricas) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
        this.pagamentoFactory = pagamentoFactory;
        this.validadorPedido = validadorPedido;
        this.statusObservable = statusObservable;
        this.metricas = metricas;
    }

    @Transactional
    public PedidoResponse criarPedido(PedidoRequest request) {
        // Chain of Responsibility: validação das etapas
        validadorPedido.validar(request);

        // Builder: construção do pedido
        PedidoBuilder builder = new PedidoBuilder();
        builder.formaPagamento(request.getFormaPagamento());

        for (ItemPedidoRequest itemReq : request.getItens()) {
            Produto produto = produtoRepository.findById(itemReq.getProdutoId())
                    .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado: " + itemReq.getProdutoId()));
            builder.adicionarItem(produto, itemReq.getQuantidade());
        }

        Pedido pedido = builder.build();
        pedido.setCliente(clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado: " + request.getClienteId())));
        // Define a referência inversa em cada item (necessário pelo mappedBy)
        pedido.getItens().forEach(i -> i.setPedido(pedido));

        // Strategy: executa o pagamento
        PagamentoStrategy pagamento = pagamentoFactory.criarPagamento(request.getFormaPagamento());
        pagamento.pagar(pedido.getValorTotal().doubleValue());

        pedido.setStatus(Pedido.Status.PAGO);
        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        // Observer: notifica mudança de status
        statusObservable.notificar(pedidoSalvo.getId(), pedidoSalvo.getStatus().toString());

        // Singleton: métrica de pedidos processados
        metricas.incrementar("pedidos.processados");

        return toResponse(pedidoSalvo);
    }

    @Transactional(readOnly = true)
    public List<PedidoResponse> listar() {
        return pedidoRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PedidoResponse buscarPorId(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pedido não encontrado: " + id));
        return toResponse(pedido);
    }

    @Transactional
    public PedidoResponse atualizarStatus(Long id, Pedido.Status novoStatus) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pedido não encontrado: " + id));
        pedido.setStatus(novoStatus);
        pedido = pedidoRepository.save(pedido);

        statusObservable.notificar(pedido.getId(), pedido.getStatus().toString());
        return toResponse(pedido);
    }

    @Transactional
    public void excluir(Long id) {
        if (!pedidoRepository.existsById(id)) {
            throw new IllegalArgumentException("Pedido não encontrado: " + id);
        }
        pedidoRepository.deleteById(id);
    }

    private PedidoResponse toResponse(Pedido p) {
        List<ItemPedidoResponse> itens = p.getItens().stream()
                .map(i -> new ItemPedidoResponse(
                        i.getId(), i.getProduto().getId(), i.getProduto().getNome(),
                        i.getQuantidade(), i.getPrecoUnitario(), i.getSubtotal()))
                .collect(Collectors.toList());
        return new PedidoResponse(
                p.getId(), p.getCliente().getId(), p.getCliente().getNome(),
                itens, p.getValorTotal(), p.getFormaPagamento(),
                p.getStatus().toString(), p.getDataCriacao()
        );
    }
}
