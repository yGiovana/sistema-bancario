# 🏦 Sistema Bancário

Simulação de um sistema bancário em Java, para o terminal, com clientes, contas e transferências via Pix. Desenvolvido como atividade da disciplina de **Programação II**.

## Funcionalidades

- Cadastro de clientes e contas
- Depósito, saque e Pix entre contas
- Bloqueio de valores inválidos e de saques acima do saldo
- Clientes com mais de uma conta

## Como rodar

É preciso ter o JDK 17 ou superior. Na raiz do projeto, escolha um dos programas.

**Pix entre contas de dois clientes:**

```bash
javac -encoding UTF-8 -d out -sourcepath src src/Q02/TestaConta.java
java -cp out Q02.TestaConta
```

**Cliente com várias contas:**

```bash
javac -encoding UTF-8 -d out -sourcepath src src/Q03/TestaContaMultiplas.java
java -cp out Q03.TestaContaMultiplas
```

Exemplo do primeiro programa, com depósitos de 100 e 50 e um Pix de 30:

```
Conta 1
Titular: Ana
Saldo: 70.0
Conta 2:
Titular: Bia
Saldo: 80.0
```

## Estrutura

| Pacote | Conteúdo |
|---|---|
| `Q01` | Classes `Cliente` e `Conta` |
| `Q02` | Programa que testa as operações entre duas contas |
| `Q03` | Versão em que o cliente tem uma lista de contas |

## Conceitos aplicados

- **Encapsulamento:** o saldo só muda por depósito, saque ou Pix
- **Herança:** as classes de `Q03` estendem as de `Q01`
- **Associação:** a conta conhece seu titular, e o cliente conhece suas contas
- **Tratamento de erros** com retorno booleano e com exceções
