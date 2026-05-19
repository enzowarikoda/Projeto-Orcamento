package com.orcamentos.backend.service;

import com.orcamentos.backend.model.Orcamento;
import com.orcamentos.backend.model.ItemOrcamento;
import com.orcamentos.backend.repository.OrcamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrcamentoService {

    private final OrcamentoRepository repository;

    public OrcamentoService(OrcamentoRepository repository) {
        this.repository = repository;
    }

    public List<Orcamento> listar() {
        return repository.findAll();
    }

    public Orcamento salvar(Orcamento orcamento) {

        double total = 0;

        for (ItemOrcamento item : orcamento.getItens()) {

            item.setOrcamento(orcamento);

            double preco = item.getMaterial().getPreco();
            double valor = 0;

            if (item.getLargura() != null && item.getAltura() != null) {
                valor = preco * item.getLargura() * item.getAltura();
            } else if (item.getQuantidade() != null) {
                valor = preco * item.getQuantidade();
            }

            item.setValor(valor);
            total += valor;
        }

        orcamento.setTotal(total);

        double lucro = orcamento.getLucro() != null ? orcamento.getLucro() : 0;
        double valorLucro = total * (lucro / 100);

        orcamento.setTotalFinal(total + valorLucro);

        return repository.save(orcamento);
    }
}