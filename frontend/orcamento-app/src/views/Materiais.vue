<script setup>
import { ref } from "vue";
import { useMateriaisStore } from "../store/materiais";

const store = useMateriaisStore();

const dialog = ref(false);

const material = ref({
  nome: "",
  tipo: "",
  preco: 0,
});

const materiais = ref([]);

function abrirDialog() {
  material.value = {
    nome: "",
    tipo: "",
    preco: 0,
  };
  dialog.value = true;
}

function adicionarMaterial() {
  if (!material.value.nome || !material.value.tipo) return;

  store.adicionarMaterial({ ...material.value });

  dialog.value = false;
}
</script>

<template>
  <v-card>
    <v-card-title class="d-flex justify-space-between">
      Materiais

      <v-btn color="primary" @click="abrirDialog"> Novo Material </v-btn>
    </v-card-title>

    <v-card-text>
      <v-table>
        <thead>
          <tr>
            <th>Nome</th>
            <th>Tipo</th>
            <th>Preço</th>
          </tr>
        </thead>

        <tbody>
          <tr v-for="(m, index) in store.materiais" :key="index">
            <td>{{ m.nome }}</td>
            <td>{{ m.tipo }}</td>
            <td>R$ {{ m.preco }}</td>
          </tr>
        </tbody>
      </v-table>
    </v-card-text>
  </v-card>

  <!-- DIALOG -->
  <v-dialog v-model="dialog" max-width="500">
    <v-card>
      <v-card-title>Novo Material</v-card-title>

      <v-card-text>
        <v-text-field v-model="material.nome" label="Nome do material" />

        <v-select
          v-model="material.tipo"
          :items="['m2', 'metro', 'unidade']"
          label="Tipo de cálculo"
        />

        <v-text-field v-model="material.preco" type="number" label="Preço" />
      </v-card-text>

      <v-card-actions>
        <v-spacer />

        <v-btn @click="dialog = false">Cancelar</v-btn>
        <v-btn color="primary" @click="adicionarMaterial"> Salvar </v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
</template>
