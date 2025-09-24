import { api } from './api'
import type { Curso } from '../types'
export const listarCursos = async (): Promise<Curso[]> => (await api.get('/cursos')).data
export const criarCurso = (c: Partial<Curso>) => api.post('/cursos', c)
export const atualizarCurso = (id: number, c: Partial<Curso>) => api.put(`/cursos/${id}`, c)
export const excluirCurso = (id: number) => api.delete(`/cursos/${id}`)
