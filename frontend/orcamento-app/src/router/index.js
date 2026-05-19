import { createRouter, createWebHistory } from "vue-router";

import Dashboard from "../views/Dashboard.vue";
import Clientes from "../views/Clientes.vue";
import Orcamentos from "../views/Orcamentos.vue";
import Materiais from "../views/Materiais.vue";

const routes = [
  { path: "/", component: Dashboard },
  { path: "/clientes", component: Clientes },
  { path: "/orcamentos", component: Orcamentos },
  { path: "/materiais", component: Materiais },
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

export default router;
