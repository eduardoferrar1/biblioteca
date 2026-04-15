
Sistema de Controle de Biblioteca Escolar

Objetivo
Criar um sistema simples para controlar emprestimos de livros em uma biblioteca escolar

Tabelas identificadas

Livro

id
titulo
autor
quantidadeDisponivel


Aluno

id
nome
turma


Emprestimo

id
livro
aluno
dataEmprestimo
dataDevolucao
devolvido

Regras de negocio
1 Não permitir cadastrar livro com titulo vazio
2 Não permitir cadastrar livro com quantidade negativa
3 Não permitir emprestimo se não houver quantidade disponivel
4 Ao emprestar livro a quantidade diminui
5 Ao devolver livro a quantidade aumenta
6 Registrar data do emprestimo
7 Registrar devolução do livro
8 Permitir consultar livros emprestados
9 Permitir consultar alunos com emprestimos em aberto
