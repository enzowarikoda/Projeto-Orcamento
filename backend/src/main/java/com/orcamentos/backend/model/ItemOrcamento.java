package com.orcamentos.backend.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class ItemOrcamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Material material;

    private Double quantidade;
    private Double largura;
    private Double altura;
    private Double valor;

    @ManyToOne
    @com.fasterxml.jackson.annotation.JsonIgnore
    private Orcamento orcamento;

    public Long getId() { return id; }

    public Material getMaterial() { return material; }
    public void setMaterial(Material material) { this.material = material; }

    public Double getQuantidade() { return quantidade; }
    public void setQuantidade(Double quantidade) { this.quantidade = quantidade; }

    public Double getLargura() { return largura; }
    public void setLargura(Double largura) { this.largura = largura; }

    public Double getAltura() { return altura; }
    public void setAltura(Double altura) { this.altura = altura; }

    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }

    public Orcamento getOrcamento() { return orcamento; }
    public void setOrcamento(Orcamento orcamento) { this.orcamento = orcamento; }
}