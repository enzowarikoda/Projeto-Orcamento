import { defineStore } from "pinia";

export const useOrcamentosStore = defineStore("orcamentos", {
  state: () => ({
    orcamentos: JSON.parse(localStorage.getItem("orcamentos")) || [],
  }),

  actions: {
    adicionarOrcamento(orcamento) {
      this.orcamentos.push(orcamento);
      this.salvar();
    },

    salvar() {
      localStorage.setItem("orcamentos", JSON.stringify(this.orcamentos));
    },
  },
});
