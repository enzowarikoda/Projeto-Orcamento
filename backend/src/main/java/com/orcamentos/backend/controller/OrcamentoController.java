package com.orcamentos.backend.controller;

import com.orcamentos.backend.model.Orcamento;
import com.orcamentos.backend.service.OrcamentoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orcamentos")
@CrossOrigin
public class OrcamentoController {

    private final OrcamentoService service;

    public OrcamentoController(OrcamentoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Orcamento> listar() {
        return service.listar();
    }

    @PostMapping
    public Orcamento salvar(@RequestBody Orcamento orcamento) {
        return service.salvar(orcamento);
    }
}