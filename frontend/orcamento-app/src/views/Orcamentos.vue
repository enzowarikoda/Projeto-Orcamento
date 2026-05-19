<script setup>
import { ref, computed } from "vue";
import { useMateriaisStore } from "../store/materiais";
import { useClientesStore } from "../store/clientes";
import { useOrcamentosStore } from "../store/orcamentos";
import jsPDF from "jspdf";

const materiaisStore = useMateriaisStore();
const clientesStore = useClientesStore();
const orcamentosStore = useOrcamentosStore();

const dialogDetalhes = ref(false);
const orcamentoSelecionado = ref(null);

// dialog
const dialog = ref(false);

// cliente
const clienteSelecionado = ref(null);

// lucro
const lucro = ref(30);

// item atual
const item = ref({
  material: null,
  largura: 0,
  altura: 0,
  comprimento: 0,
  quantidade: 1,
});

// lista de itens
const itens = ref([]);

// cálculo
function calcularValor() {
  if (!item.value.material) return 0;

  const preco = item.value.material.preco;
  const tipo = item.value.material.tipo;

  if (tipo === "m2") {
    return item.value.largura * item.value.altura * preco;
  }

  if (tipo === "metro") {
    return item.value.comprimento * preco;
  }

  if (tipo === "unidade") {
    return item.value.quantidade * preco;
  }

  return 0;
}

// adicionar item
function adicionarItem() {
  const valor = calcularValor();

  itens.value.push({
    ...item.value,
    valor,
  });

  item.value = {
    material: null,
    largura: 0,
    altura: 0,
    comprimento: 0,
    quantidade: 1,
  };
}

// totais
const total = computed(() => {
  return itens.value.reduce((acc, i) => acc + i.valor, 0);
});

const totalComLucro = computed(() => {
  return total.value + (total.value * lucro.value) / 100;
});

// salvar
function salvarOrcamento() {
  if (!clienteSelecionado.value || itens.value.length === 0) {
    alert("Preencha tudo");
    return;
  }

  orcamentosStore.adicionarOrcamento({
    cliente: clienteSelecionado.value,
    itens: itens.value,
    total: total.value,
    lucro: lucro.value,
    totalFinal: totalComLucro.value,
    data: new Date().toLocaleString(),
  });

  // reset
  clienteSelecionado.value = null;
  itens.value = [];
  dialog.value = false;
}

// abrir dialog
function abrirDialog() {
  clienteSelecionado.value = null;
  itens.value = [];
  dialog.value = true;
}

function abrirDetalhes(orcamento) {
  orcamentoSelecionado.value = orcamento;
  dialogDetalhes.value = true;
}

function deletarOrcamento(index) {
  orcamentosStore.orcamentos.splice(index, 1);
  orcamentosStore.salvar();
}

function gerarPDF(orcamento) {
  const doc = new jsPDF();

  // TÍTULO
  doc.setFontSize(18);
  doc.text("Orçamento", 14, 20);

  // CLIENTE
  doc.setFontSize(12);
  doc.text(`Cliente: ${orcamento.cliente.nome}`, 14, 30);
  doc.text(`Empresa: ${orcamento.cliente.empresa}`, 14, 36);
  doc.text(`Telefone: ${orcamento.cliente.telefone}`, 14, 42);

  // LINHA
  doc.line(14, 45, 196, 45);

  // ITENS
  let y = 55;

  doc.text("Itens:", 14, y);
  y += 10;

  orcamento.itens.forEach((item) => {
    let detalhe = "";

    if (item.material.tipo === "m2") {
      detalhe = `${item.largura} x ${item.altura} m`;
    }

    if (item.material.tipo === "metro") {
      detalhe = `${item.comprimento} m`;
    }

    if (item.material.tipo === "unidade") {
      detalhe = `${item.quantidade} un`;
    }

    doc.text(
      `${item.material.nome} - ${detalhe} - R$ ${item.valor.toFixed(2)}`,
      14,
      y,
    );

    y += 8;
  });

  // LINHA FINAL
  y += 5;
  doc.line(14, y, 196, y);

  y += 10;

  // VALORES
  doc.text(`Custo: R$ ${orcamento.total.toFixed(2)}`, 14, y);
  y += 6;

  doc.text(`Lucro: ${orcamento.lucro}%`, 14, y);
  y += 6;

  doc.setFontSize(14);
  doc.text(`Total: R$ ${orcamento.totalFinal.toFixed(2)}`, 14, y);

  // SALVAR
  doc.save(`orcamento-${orcamento.cliente.nome}.pdf`);
}

function editarOrcamento(orcamento) {
  clienteSelecionado.value = orcamento.cliente;
  itens.value = [...orcamento.itens];
  lucro.value = orcamento.lucro;

  dialog.value = true;
}
</script>

<template>
  <!-- LISTA -->
  <v-card>
    <v-card-title class="d-flex justify-space-between">
      Orçamentos

      <v-btn color="primary" @click="abrirDialog"> Novo Orçamento </v-btn>
    </v-card-title>

    <v-card-text>
      <v-table>
        <thead>
          <tr>
            <th>Cliente</th>
            <th>Data</th>
            <th>Total</th>
            <th>Ações</th>
          </tr>
        </thead>

        <tbody>
          <tr v-for="(o, index) in orcamentosStore.orcamentos" :key="index">
            <td>{{ o.cliente.nome }}</td>
            <td>{{ o.data }}</td>
            <td>R$ {{ o.totalFinal.toFixed(2) }}</td>
            <td>
              <v-tooltip text="Visualizar">
                <template #activator="{ props }">
                  <v-btn icon v-bind="props" @click.stop="abrirDetalhes(o)">
                    <v-icon>mdi-eye</v-icon>
                  </v-btn>
                </template>
              </v-tooltip>

              <v-tooltip text="Editar">
                <template #activator="{ props }">
                  <v-btn
                    icon
                    color="blue"
                    v-bind="props"
                    @click.stop="editarOrcamento(o)"
                  >
                    <v-icon>mdi-pencil</v-icon>
                  </v-btn>
                </template>
              </v-tooltip>

              <v-tooltip text="Excluir">
                <template #activator="{ props }">
                  <v-btn
                    icon
                    color="red"
                    v-bind="props"
                    @click.stop="deletarOrcamento(index)"
                  >
                    <v-icon>mdi-delete</v-icon>
                  </v-btn>
                </template>
              </v-tooltip>

              <v-tooltip text="Gerar PDF">
                <template #activator="{ props }">
                  <v-btn
                    icon
                    color="green"
                    v-bind="props"
                    @click.stop="gerarPDF(o)"
                  >
                    <v-icon>mdi-file-pdf-box</v-icon>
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
  <v-dialog v-model="dialog" max-width="900">
    <v-card>
      <v-card-title>Novo Orçamento</v-card-title>

      <v-card-text>
        <!-- CLIENTE -->
        <v-select
          v-model="clienteSelecionado"
          :items="clientesStore.clientes"
          item-title="nome"
          label="Cliente"
          return-object
        />

        <!-- ITENS -->
        <v-row class="mt-2">
          <v-col cols="4">
            <v-select
              v-model="item.material"
              :items="materiaisStore.materiais"
              item-title="nome"
              label="Material"
              return-object
            />
          </v-col>

          <v-col cols="2" v-if="item.material?.tipo === 'm2'">
            <v-text-field v-model="item.largura" label="Largura" />
          </v-col>

          <v-col cols="2" v-if="item.material?.tipo === 'm2'">
            <v-text-field v-model="item.altura" label="Altura" />
          </v-col>

          <v-col cols="2" v-if="item.material?.tipo === 'metro'">
            <v-text-field v-model="item.comprimento" label="Metro" />
          </v-col>

          <v-col cols="2" v-if="item.material?.tipo === 'unidade'">
            <v-text-field v-model="item.quantidade" label="Qtd" />
          </v-col>

          <v-col cols="2">
            <v-btn color="success" @click="adicionarItem"> Add </v-btn>
          </v-col>
        </v-row>

        <!-- LISTA DE ITENS -->
        <v-table class="mt-4">
          <thead>
            <tr>
              <th>Material</th>
              <th>Valor</th>
            </tr>
          </thead>

          <tbody>
            <tr v-for="(i, index) in itens" :key="index">
              <td>{{ i.material.nome }}</td>
              <td>R$ {{ i.valor.toFixed(2) }}</td>
            </tr>
          </tbody>
        </v-table>

        <!-- LUCRO -->
        <v-text-field
          v-model="lucro"
          type="number"
          label="Lucro (%)"
          class="mt-4"
        />

        <!-- TOTAL -->
        <div class="mt-4">
          <p>Custo: R$ {{ total.toFixed(2) }}</p>
          <p>Total com lucro: R$ {{ totalComLucro.toFixed(2) }}</p>
        </div>
      </v-card-text>

      <v-card-actions>
        <v-spacer />

        <v-btn @click="dialog = false">Cancelar</v-btn>
        <v-btn color="primary" @click="salvarOrcamento"> Salvar </v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
  <v-dialog v-model="dialogDetalhes" max-width="800">
    <v-card v-if="orcamentoSelecionado">
      <v-card-title> Detalhes do Orçamento </v-card-title>

      <v-card-text>
        <!-- CLIENTE -->
        <h3>Cliente</h3>
        <p><strong>Nome:</strong> {{ orcamentoSelecionado.cliente.nome }}</p>
        <p>
          <strong>Empresa:</strong> {{ orcamentoSelecionado.cliente.empresa }}
        </p>
        <p>
          <strong>Telefone:</strong> {{ orcamentoSelecionado.cliente.telefone }}
        </p>

        <v-divider class="my-3" />

        <!-- ITENS -->
        <h3>Itens</h3>

        <v-table>
          <thead>
            <tr>
              <th>Material</th>
              <th>Detalhes</th>
              <th>Valor</th>
            </tr>
          </thead>

          <tbody>
            <tr v-for="(i, index) in orcamentoSelecionado.itens" :key="index">
              <td>{{ i.material.nome }}</td>

              <td>
                <span v-if="i.material.tipo === 'm2'">
                  {{ i.largura }} x {{ i.altura }} m
                </span>

                <span v-if="i.material.tipo === 'metro'">
                  {{ i.comprimento }} m
                </span>

                <span v-if="i.material.tipo === 'unidade'">
                  {{ i.quantidade }} un
                </span>
              </td>

              <td>R$ {{ i.valor.toFixed(2) }}</td>
            </tr>
          </tbody>
        </v-table>

        <v-divider class="my-3" />

        <!-- VALORES -->
        <p>
          <strong>Custo:</strong> R$ {{ orcamentoSelecionado.total.toFixed(2) }}
        </p>
        <p><strong>Lucro:</strong> {{ orcamentoSelecionado.lucro }}%</p>
        <h2>
          <strong>Total Final:</strong> R$
          {{ orcamentoSelecionado.totalFinal.toFixed(2) }}
        </h2>

        <p class="mt-2">
          <strong>Data:</strong> {{ orcamentoSelecionado.data }}
        </p>
      </v-card-text>

      <v-card-actions>
        <v-spacer />
        <v-btn @click="dialogDetalhes = false">Fechar</v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
</template>
