import { api } from './api'
import type { Aluno, AlunoRequest } from '../types'
export const listarAlunos = async (): Promise<Aluno[]> => (await api.get('/alunos')).data
export const criarAluno = (a: AlunoRequest) => api.post('/alunos', a)
export const atualizarAluno = (id: number, a: AlunoRequest) => api.put(`/alunos/${id}`, a)
export const excluirAluno = (id: number) => api.delete(`/alunos/${id}`)
