package com.itb.tcc.mif3an.pizzaria.model.controller;

import com.itb.tcc.mif3an.pizzaria.model.entity.Pedido;
import com.itb.tcc.mif3an.pizzaria.model.repository.PedidoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository repository;

    public PedidoController(PedidoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Pedido> getPedidos() {
        return repository.findAll();
    }

    @PostMapping
    public Pedido criarPedido(@RequestBody Pedido pedido) {
        // Regra de negócio simples: Se não mandarem o status, começa como 'pendente'
        if (pedido.getStatus() == null || pedido.getStatus().trim().isEmpty()) {
            pedido.setStatus("pendente");
        }
        return repository.save(pedido);
    }

    @GetMapping("/{id}")
    public Pedido buscar(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }
}