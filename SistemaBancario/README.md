# Sistema Bancário Simples

Criação de conta com banco, agência e tipo (corrente ou poupança), crédito, débito, consulta de saldo, consulta de dados e encerramento.

## Código

- **ContaBancaria.java**: concentra os dados e regras da conta. Os atributos privados impedem alterações diretas. BigDecimal mantém os valores monetários com precisão de centavos. Saldo começa em zero; crédito e débito exigem valores positivos. Débito exige saldo suficiente. O encerramento exige saldo zero e bloqueia novas operações.
- **Entrada.java**: lê linhas, rejeita campos vazios, opções fora do menu e valores inválidos. Usa try/catch para tratar falhas de conversão e permite tentar novamente. Valores aceitam vírgula ou ponto, até duas casas decimais, sem separador de milhar.
- **Main.java**: cria a conta e mantém o menu com while. Usa try/catch para mostrar mensagens de erro sem derrubar o programa. A execução normal termina quando o usuário encerra a conta. O fechamento externo da entrada também é tratado.

## Executar e demonstrar

NetBeans: **Arquivo → Abrir Projeto → SistemaBancario → F6**. Classe principal: **banco.Main**.
Clique na janela Saída para digitar. Crie uma conta; credite 100; debite 30; consulte o saldo (70); debite os 70 restantes; escolha **5** para encerrar.
Tire o print da saída e salve em **prints/print-execucao.png**. Mais exemplos no guia da pasta principal.
Alternativa no Windows: execute **executar.bat** com JDK instalado.

Aplicação acadêmica: os dados são mantidos somente em memória durante a execução.
