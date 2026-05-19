import { defineStore } from "pinia";

export const useClientesStore = defineStore("clientes", {
  state: () => ({
    clientes: JSON.parse(localStorage.getItem("clientes")) || [],
  }),

  actions: {
    adicionarCliente(cliente) {
      this.clientes.push(cliente);
      this.salvar();
    },

    salvar() {
      localStorage.setItem("clientes", JSON.stringify(this.clientes));
    },
  },
});
