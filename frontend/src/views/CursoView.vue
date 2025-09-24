<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { listarCursos, criarCurso, atualizarCurso, excluirCurso } from '../service/cursos'
import type { Curso } from '../types'

const cursos = ref<Curso[]>([])
const loading = ref(false)
const dialog = ref(false)
const isEdit = ref(false)
const editId = ref<number | null>(null)
const nome = ref('')
const snackbar = ref({ show: false, text: '' })

const headers = [
  { title: 'Nome', key: 'nome' },
  { title: 'Ações', key: 'acoes', sortable: false },
]

async function carregar() {
  loading.value = true
  try { cursos.value = await listarCursos() } finally { loading.value = false }
}

function novo() { isEdit.value = false; nome.value = ''; dialog.value = true }
function editar(c: Curso) { isEdit.value = true; editId.value = c.id; nome.value = c.nome; dialog.value = true }

async function salvar() {
  if (!nome.value.trim()) return msg('Nome é obrigatório')
  loading.value = true
  try {
    if (isEdit.value && editId.value != null) await atualizarCurso(editId.value, { nome: nome.value })
    else await criarCurso({ nome: nome.value })
    dialog.value = false
    await carregar()
    msg(isEdit.value ? 'Curso atualizado' : 'Curso criado')
  } catch (e: any) { msg('Erro ao salvar (nome único?)') } finally { loading.value = false }
}

async function remover(id: number) {
  if (!confirm('Excluir este curso?')) return
  loading.value = true
  try { await excluirCurso(id); await carregar(); msg('Curso excluído') }
  catch (e: any) { msg(e?.response?.data?.erro ?? 'Não foi possível excluir (alunos vinculados?)') }
  finally { loading.value = false }
}

function msg(t: string) { snackbar.value = { show: true, text: t } }

onMounted(carregar)
</script>

<template>
  <v-container>
    <v-row class="mb-4" align="center" justify="space-between">
      <h2>Cursos</h2>
      <v-btn @click="novo">Novo Curso</v-btn>
    </v-row>

    <v-data-table :headers="headers" :items="cursos" :loading="loading" items-per-page="5">
      <template #item.acoes="{ item }">
        <v-btn size="small" variant="text" @click="editar(item)">Editar</v-btn>
        <v-btn size="small" variant="text" @click="remover(item.id)">Excluir</v-btn>
      </template>
    </v-data-table>

    <v-dialog v-model="dialog" max-width="480">
      <v-card>
        <v-card-title>{{ isEdit ? 'Editar Curso' : 'Novo Curso' }}</v-card-title>
        <v-card-text>
          <v-text-field v-model="nome" label="Nome *" />
        </v-card-text>
        <v-card-actions>
          <v-spacer />
          <v-btn variant="text" @click="dialog=false">Cancelar</v-btn>
          <v-btn @click="salvar">Salvar</v-btn>
        </v-card-actions>
      </v-card>
    </v-dialog>

    <v-snackbar v-model="snackbar.show" :timeout="2500">{{ snackbar.text }}</v-snackbar>
  </v-container>
</template>
