<script setup lang="ts">
import { ref, onMounted, computed } from 'vue'
import { listarAlunos, criarAluno, atualizarAluno, excluirAluno } from '../service/alunos'
import { listarCursos } from '../service/cursos'
import type { Aluno, AlunoRequest, Curso } from '../types'

const alunos = ref<Aluno[]>([])
const cursos = ref<Curso[]>([])
const loading = ref(false)
const snackbar = ref({ show: false, text: '' })
const dialog = ref(false)
const isEdit = ref(false)
const form = ref<AlunoRequest>({ nome: '', email: '', cursoId: 0 })
const editId = ref<number | null>(null)

const headers = [
  { title: 'Nome', key: 'nome' },
  { title: 'Email', key: 'email' },
  { title: 'Curso', key: 'cursoNome' },
  { title: 'Ações', key: 'acoes', sortable: false },
]

const tabelaAlunos = computed(() =>
  alunos.value.map(aluno => ({
    ...aluno,
    cursoNome: aluno.curso?.nome ?? 'Sem curso',
  })),
)

const cursosOptions = computed(() => cursos.value.map(c => ({ title: c.nome, value: c.id })))

async function carregar() {
  loading.value = true
  try {
    [alunos.value, cursos.value] = await Promise.all([listarAlunos(), listarCursos()])
  } finally { loading.value = false }
}

function novo() {
  isEdit.value = false
  form.value = { nome: '', email: '', cursoId: 0 }
  dialog.value = true
}

function editar(a: Aluno) {
  isEdit.value = true
  editId.value = a.id
  form.value = { nome: a.nome, email: a.email, cursoId: a.curso.id }
  dialog.value = true
}

async function salvar() {
  if (!form.value.nome?.trim()) return msg('Nome é obrigatório')
  if (!form.value.cursoId) return msg('Selecione um curso')
  loading.value = true
  try {
    if (isEdit.value && editId.value != null) {
      await atualizarAluno(editId.value, form.value)
      msg('Aluno atualizado')
    } else {
      await criarAluno(form.value)
      msg('Aluno criado')
    }
    dialog.value = false
    await carregar()
  } catch (e: any) { msg(extrairErro(e)) } finally { loading.value = false }
}

async function remover(id: number) {
  if (!confirm('Excluir este aluno?')) return
  loading.value = true
  try { await excluirAluno(id); msg('Aluno excluído'); await carregar() }
  catch (e: any) { msg(extrairErro(e)) } finally { loading.value = false }
}

function msg(t: string) { snackbar.value = { show: true, text: t } }
function extrairErro(e: any) {
  const m = e?.response?.data?.erro ?? e?.response?.data?.[0]?.mensagem ?? 'Erro inesperado'
  return String(m)
}

onMounted(carregar)
</script>

<template>
  <v-container>
    <v-row class="mb-4" align="center" justify="space-between">
      <h2>Alunos</h2>
      <v-btn @click="novo">Novo Aluno</v-btn>
    </v-row>

    <v-data-table
      :headers="headers"
      :items="tabelaAlunos"
      :loading="loading"
      items-per-page="5"
      class="elevation-1"
    >
      <template #item.acoes="{ item }">
        <v-btn size="small" variant="text" @click="editar(item)">Editar</v-btn>
        <v-btn size="small" variant="text" @click="remover(item.id)">Excluir</v-btn>
      </template>
    </v-data-table>

    <v-dialog v-model="dialog" max-width="520">
      <v-card>
        <v-card-title>{{ isEdit ? 'Editar Aluno' : 'Novo Aluno' }}</v-card-title>
        <v-card-text>
          <v-form>
            <v-text-field v-model="form.nome" label="Nome *" />
            <v-text-field v-model="form.email" label="Email" type="email" />
            <v-select
              v-model="form.cursoId"
              label="Curso *"
              :items="cursosOptions"
              :loading="loading && !cursos.length"
            />
          </v-form>
        </v-card-text>
        <v-card-actions>
          <v-spacer />
          <v-btn @click="dialog = false" variant="text">Cancelar</v-btn>
          <v-btn @click="salvar">Salvar</v-btn>
        </v-card-actions>
      </v-card>
    </v-dialog>

    <v-snackbar v-model="snackbar.show" :timeout="2500">
      {{ snackbar.text }}
    </v-snackbar>
  </v-container>
</template>
