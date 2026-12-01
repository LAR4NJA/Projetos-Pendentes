# Biblioteca Simples

Sistema de terminal para gerenciar livros, membros, empréstimos e devoluções usando POO.

## Código

- **Livro.java**: guarda ID, título, autor e disponibilidade. Emprestar e devolver alteram o estado do livro com validação.
- **Membro.java**: guarda identificação e nome do membro.
- **Emprestimo.java**: relaciona um livro a um membro. Bloqueia empréstimo de livro indisponível e devolução repetida.
- **Main.java**: guarda os registros em listas, gera IDs sequenciais e apresenta o menu. Valida campos vazios e trata opções não numéricas e IDs inexistentes com try/catch.

Conceitos: classes, objetos, construtores, encapsulamento, associação entre objetos, métodos e listas.
Os dados permanecem somente em memória e são reiniciados quando a aplicação é aberta novamente.

## Executar

NetBeans: **Arquivo → Abrir Projeto → BibliotecaSimples → F6**. Classe principal: **biblioteca.Main**.
Cadastre um livro e um membro, use os IDs para emprestar e devolver. Consulte o guia principal para a sequência completa.
Tire o print da saída e salve em **prints/print-execucao.png**.
Alternativa no Windows: execute **executar.bat** com JDK instalado.
