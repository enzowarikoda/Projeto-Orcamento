<template>
  <v-app>
    <v-app-bar app color="blue-darken-2" dark>
      <v-toolbar-title>Orçamento App</v-toolbar-title>
    </v-app-bar>

    <v-navigation-drawer app>
      <v-list>
        <v-list-item to="/" link title="Dashboard" />
        <v-list-item to="/clientes" link title="Clientes" />
        <v-list-item to="/orcamentos" link title="Orçamentos" />
        <v-list-item to="/materiais" link title="Materiais" />
      </v-list>
    </v-navigation-drawer>

    <v-main>
      <v-container>
        <router-view />
      </v-container>
    </v-main>
  </v-app>
</template>
