package com.itb.tcc.mif3an.pizzaria.model.controller;

import com.itb.tcc.mif3an.pizzaria.model.entity.Destino;
import com.itb.tcc.mif3an.pizzaria.model.repository.DestinoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/destinos")
public class DestinoController {
    // ... resto do seu código continua igual ...


    private final DestinoRepository repository;

    public DestinoController(DestinoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Destino> getDestinos() {
        // Usando o método que criamos no repository para não mostrar destinos inativos (deletados)
        return repository.findByAtivoTrue();
    }

    @PostMapping
    public Destino criarDestino(@RequestBody Destino destino) {
        // Garante que todo novo destino criado já venha ativado por padrão
        if (destino.getAtivo() == null) {
            destino.setAtivo(true);
        }
        return repository.save(destino);
    }

    @GetMapping("/{id}")
    public Destino buscar(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }
}