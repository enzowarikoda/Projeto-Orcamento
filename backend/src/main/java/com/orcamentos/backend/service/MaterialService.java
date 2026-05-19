package com.orcamentos.backend.service;

import com.orcamentos.backend.model.Material;
import com.orcamentos.backend.repository.MaterialRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaterialService {

    private final MaterialRepository repository;

    public MaterialService(MaterialRepository repository) {
        this.repository = repository;
    }

    public List<Material> listar() {
        return repository.findAll();
    }

    public Material buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Material salvar(Material material) {
        return repository.save(material);
    }

    public Material atualizar(Long id, Material material) {
        material.setId(id);
        return repository.save(material);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}