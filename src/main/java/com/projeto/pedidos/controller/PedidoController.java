package com.projeto.pedidos.controller;

import com.projeto.pedidos.designpatterns.facade.CompraFacade;
import com.projeto.pedidos.dto.PedidoRequest;
import com.projeto.pedidos.dto.PedidoResponse;
import com.projeto.pedidos.model.Pedido;
import com.projeto.pedidos.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;
    private final CompraFacade compraFacade;

    public PedidoController(PedidoService pedidoService, CompraFacade compraFacade) {
        this.pedidoService = pedidoService;
        this.compraFacade = compraFacade;
    }

    @PostMapping
    public ResponseEntity<PedidoResponse> criar(@Valid @RequestBody PedidoRequest request) {
        PedidoResponse criado = compraFacade.finalizarCompra(request);
        return ResponseEntity.created(URI.create("/pedidos/" + criado.getId())).body(criado);
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponse>> listar() {
        return ResponseEntity.ok(pedidoService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<PedidoResponse> atualizarStatus(@PathVariable Long id,
                                                          @RequestParam Pedido.Status status) {
        return ResponseEntity.ok(pedidoService.atualizarStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        pedidoService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
