# Como executar e tirar os prints

## Abrir cada projeto

Extraia o ZIP. No NetBeans: **Arquivo → Abrir Projeto** (Ctrl+Shift+O).
Entre na pasta das atividades e abra **BibliotecaSimples**, **HeroisDoJogo** ou **SistemaBancario**.
Cada projeto contém build.xml, nbproject e src. Execute o projeto selecionado com **F6**.
Use **Executar Projeto**, não **Executar Arquivo**.

## 1. Biblioteca Simples

Na janela Saída, digite uma resposta por vez e pressione Enter:

| Ação | Respostas, em ordem |
| --- | --- |
| Cadastrar livro | 1 → Dom Casmurro → Machado de Assis |
| Cadastrar membro | 3 → Pedro |
| Realizar empréstimo | 5 → 1 → 1 |
| Mostrar empréstimo | 7 |
| Mostrar livro emprestado | 2 |
| Devolver | 6 → 1 |
| Mostrar livro disponível | 2 |
| Encerrar | 0 |

Tire um print mostrando o empréstimo e outro mostrando a devolução, se a saída não couber inteira.
Salve em **BibliotecaSimples/prints/print-execucao.png**.

## 2. Heróis do Jogo

Ao pressionar F6, a demonstração é automática: Arthur, Merlin e Robin mostram seus dados e realizam ataques.
Tire um print da saída com os heróis e os ataques. Salve em **HeroisDoJogo/prints/print-execucao.png**.
Você pode aumentar a janela Saída ou diminuir a fonte para caber mais conteúdo.

## 3. Sistema Bancário

| Ação | Respostas, em ordem |
| --- | --- |
| Criar conta corrente | Banco Exemplo → 0001 → 1 |
| Creditar 100 reais | 1 → 100 |
| Debitar 30 reais | 2 → 30 |
| Consultar saldo de 70 reais | 3 |
| Demonstrar proteção contra entrada inválida | abc |
| Demonstrar saldo insuficiente | 2 → 999 |
| Zerar o saldo para encerrar | 2 → 70 |
| Encerrar conta e finalizar programa | 5 |

Valores aceitam vírgula ou ponto: **100,50** ou **100.50**, sem separador de milhar.
Saldo inicial: zero. Não aceita valores negativos ou nulos, mais de duas casas decimais ou débito maior que o saldo.
A conta só encerra com saldo zero. O menu continua até o encerramento ser realizado.
Tire o print do saldo e das operações e, se necessário, outro do encerramento.
Salve em **SistemaBancario/prints/print-execucao.png**.

## Enviar as imagens ao GitHub

1. Abra a pasta **prints** da atividade no GitHub.
2. Escolha **Add file → Upload files**.
3. Envie o print e confirme em **Commit changes**.
4. Entregue o link da pasta da atividade conforme as orientações do professor.

Os dados dos menus ficam apenas na memória e são reiniciados ao executar novamente.
