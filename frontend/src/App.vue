<script setup lang="ts">
import { ref } from 'vue'
import AlunoView from './views/AlunoView.vue'
import CursoView from './views/CursoView.vue'

const activeTab = ref<'alunos' | 'cursos'>('alunos')
</script>

<template>
  <v-app>
    <v-app-bar color="primary" density="comfortable" flat>
      <v-app-bar-title>Autoestudo</v-app-bar-title>
    </v-app-bar>

    <v-main>
      <v-container class="py-6" max-width="1200">
        <v-tabs v-model="activeTab" color="primary" class="mb-4">
          <v-tab value="alunos">Alunos</v-tab>
          <v-tab value="cursos">Cursos</v-tab>
        </v-tabs>

        <v-window v-model="activeTab" class="rounded-lg bg-surface">
          <v-window-item value="alunos">
            <AlunoView />
          </v-window-item>
          <v-window-item value="cursos">
            <CursoView />
          </v-window-item>
        </v-window>
      </v-container>
    </v-main>
  </v-app>
</template>
