import { defineStore } from "pinia";

export const useMateriaisStore = defineStore("materiais", {
  state: () => ({
    materiais: JSON.parse(localStorage.getItem("materiais")) || [],
  }),

  actions: {
    adicionarMaterial(material) {
      this.materiais.push(material);
      this.salvar();
    },

    salvar() {
      localStorage.setItem("materiais", JSON.stringify(this.materiais));
    },
  },
});
