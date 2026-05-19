<script setup>
import api from "../services/api";
import { onMounted, ref } from "vue";

const dialog = ref(false);

const cliente = ref({
  nome: "",
  telefone: "",
  endereco: "",
  empresa: "",
});

const clientes = ref([]);

onMounted(async () => {
  const response = await api.get("/clientes");
  clientes.value = response.data;
});

function abrirDialog() {
  cliente.value = {
    nome: "",
    telefone: "",
    endereco: "",
    empresa: "",
  };
  dialog.value = true;
}

async function adicionarCliente() {
  const response = await api.post("/clientes", cliente.value);

  clientes.value.push(response.data);

  dialog.value = false;
}

async function deletarCliente(id) {
  await api.delete(`/clientes/${id}`);

  const response = await api.get("/clientes");
  clientes.value = response.data;
}

function visualizarCliente(cliente) {
  console.log(cliente);
}

function editarCliente(cliente) {
  console.log(cliente);
}
</script>

<template>
  <v-card>
    <v-card-title class="d-flex justify-space-between">
      Clientes

      <v-btn color="primary" @click="abrirDialog"> Novo Cliente </v-btn>
    </v-card-title>

    <v-card-text>
      <v-table>
        <thead>
          <tr>
            <th>Nome</th>
            <th>Empresa</th>
            <th>Telefone</th>
            <th>Endereço</th>
            <th>Ações</th>
          </tr>
        </thead>

        <tbody>
          <tr v-for="c in clientes" :key="c.id">
            <td>{{ c.nome }}</td>
            <td>{{ c.empresa }}</td>
            <td>{{ c.telefone }}</td>
            <td>{{ c.endereco }}</td>

            <td>
              <!-- VISUALIZAR -->
              <v-tooltip text="Visualizar">
                <template #activator="{ props }">
                  <v-btn icon v-bind="props" @click="visualizarCliente(c)">
                    <v-icon>mdi-eye</v-icon>
                  </v-btn>
                </template>
              </v-tooltip>

              <!-- EDITAR -->
              <v-tooltip text="Editar">
                <template #activator="{ props }">
                  <v-btn
                    icon
                    color="blue"
                    v-bind="props"
                    @click="editarCliente(c)"
                  >
                    <v-icon>mdi-pencil</v-icon>
                  </v-btn>
                </template>
              </v-tooltip>

              <!-- DELETAR -->
              <v-tooltip text="Excluir">
                <template #activator="{ props }">
                  <v-btn
                    icon
                    color="red"
                    v-bind="props"
                    @click="deletarCliente(c.id)"
                  >
                    <v-icon>mdi-delete</v-icon>
                  </v-btn>
                </template>
              </v-tooltip>
            </td>
          </tr>
        </tbody>
      </v-table>
    </v-card-text>
  </v-card>

  <!-- DIALOG -->
  <v-dialog v-model="dialog" max-width="600">
    <v-card>
      <v-card-title>Novo Cliente</v-card-title>

      <v-card-text>
        <v-row>
          <v-col cols="6">
            <v-text-field v-model="cliente.nome" label="Nome" />
          </v-col>

          <v-col cols="6">
            <v-text-field v-model="cliente.empresa" label="Empresa" />
          </v-col>

          <v-col cols="6">
            <v-text-field v-model="cliente.telefone" label="Telefone" />
          </v-col>

          <v-col cols="6">
            <v-text-field v-model="cliente.endereco" label="Endereço" />
          </v-col>
        </v-row>
      </v-card-text>

      <v-card-actions>
        <v-spacer />

        <v-btn color="grey" @click="dialog = false"> Cancelar </v-btn>

        <v-btn color="primary" @click="adicionarCliente"> Salvar </v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
</template>
