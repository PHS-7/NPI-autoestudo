export interface Curso { id: number; nome: string }
export interface Aluno { id: number; nome: string; email?: string; curso: Curso }
export interface AlunoRequest { nome: string; email?: string; cursoId: number }
