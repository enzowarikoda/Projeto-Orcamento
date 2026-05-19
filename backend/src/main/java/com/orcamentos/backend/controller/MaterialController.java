package com.orcamentos.backend.controller;

import com.orcamentos.backend.model.Material;
import com.orcamentos.backend.service.MaterialService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/materiais")
@CrossOrigin
public class MaterialController {

    private final MaterialService service;

    public MaterialController(MaterialService service) {
        this.service = service;
    }

    @GetMapping
    public List<Material> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Material buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Material salvar(@RequestBody Material material) {
        return service.salvar(material);
    }

    @PutMapping("/{id}")
    public Material atualizar(@PathVariable Long id, @RequestBody Material material) {
        return service.atualizar(id, material);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}