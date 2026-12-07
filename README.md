# CleanCode

Exercícios em Java para praticar princípios de Clean Code: nomes descritivos, métodos pequenos, constantes no lugar de números soltos, retornos antecipados e tratamento de erros.

## Requisitos

- JDK 8 ou superior

## Como executar

Cada arquivo é um programa independente, com seu próprio `main`:

```bash
git clone https://github.com/Leo300609/CleanCode.git
cd CleanCode
javac -encoding UTF-8 Exercicio01.java
java Exercicio01
```

Troque `Exercicio01` pelo nome da classe que quiser rodar.

## Programas

| Arquivo | O que faz |
|---|---|
| `Exercicio01.java` | Multiplica um valor pela quantidade |
| `Exercicio02.java` | Verifica se uma pessoa é maior de idade |
| `Exercicio03.java` | Calcula o total de uma compra: 10% de desconto acima de 200, senão soma 15 de frete |
| `Exercicio05.java` | Mostra a soma, a média e a maior nota de uma lista |
| `Exercicio06.java` | Calcula a média de duas turmas |
| `Exercicio07.java` | Aprova um empréstimo se a idade for ao menos 18, o nome estiver limpo e a renda for ao menos 2500 |
| `Exercicio08.java` | Lê nome e idade pelo terminal e salva em `cadastro.txt` |
| `Exercicio09.java` | Lê e exibe o conteúdo de `alunos.txt` |
| `CalculoDeBonus.java` | Calcula um bônus de 20% sobre o salário base |
| `SistemaDeComissao.java` | Calcula a comissão por faixa de venda |

### Faixas de comissão

| Valor da venda | Comissão |
|---|---|
| Até 0 | nenhuma |
| Abaixo de 1000 | 5% |
| De 1000 a 5000 | 10% |
| Acima de 5000 | 15% |

## Observações

- O `Exercicio09` procura o arquivo `alunos.txt` na pasta onde o programa é executado. Ele não vem no repositório, então crie um antes de rodar.
- O `Exercicio08` sobrescreve o `cadastro.txt` a cada execução.
