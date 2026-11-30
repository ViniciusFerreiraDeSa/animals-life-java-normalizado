# Animals Life — Sistema de Gestão de Clínica Veterinária

Aplicação de console desenvolvida em **Java 17**, sem Spring Boot e sem bibliotecas externas. O projeto representa os processos básicos de uma clínica veterinária e acompanha o modelo de dados normalizado elaborado na atividade de Modelagem de Banco de Dados.

## Funcionalidades

- Cadastro de clientes e seus animais.
- Cadastro de veterinários.
- Agendamento de consultas com validação de conflito de horário do veterinário.
- Registro de consulta com sintomas, diagnóstico, tratamento e observações.
- Registro de cada vacina aplicada ao animal em um registro separado.
- Registro de pagamento associado a uma consulta.
- Listagem dos registros cadastrados.

## Modelo de dados utilizado

| Classe | Principais dados | Relação |
|---|---|---|
| `Cliente` | nome, CPF, telefone, e-mail, endereço | Um cliente pode ter vários animais. |
| `Animal` | nome, espécie, raça, nascimento, sexo | Cada animal pertence a um cliente. |
| `Veterinario` | nome, CRMV, especialidade, telefone | Um veterinário pode ter vários agendamentos. |
| `Agendamento` | animal, veterinário, data, horário, status | Pode gerar no máximo uma consulta. |
| `Consulta` | data, sintomas, diagnóstico, tratamento, observações | Guarda os dados clínicos do atendimento. |
| `VacinaAplicada` | animal, vacina, data de aplicação, próxima dose | Um animal pode ter várias aplicações. |
| `Pagamento` | consulta, valor, data, forma, status | No modelo atual, cada consulta pode ter no máximo um pagamento. |

O histórico clínico é representado pelos dados clínicos da própria classe `Consulta`. A entidade `VacinaAplicada` mantém cada aplicação separada, evitando armazenar uma lista de vacinas em um único atributo.

## Tecnologias e conceitos

- Java 17.
- Programação Orientada a Objetos: classes, objetos, atributos privados, construtores e métodos.
- `ArrayList` e `List` para armazenar objetos durante a execução.
- `Scanner` para entrada de dados pelo terminal.
- `LocalDate` e `LocalTime` para datas e horários.
- Condicionais, laços, métodos e tratamento de exceções.
- Stream API para verificar conflito de agendamento.

## Estrutura de pastas

```text
animals-life-java-normalizado/
├── src/
│   └── com/
│       └── animalslife/
│           ├── Main.java
│           └── model/
│               ├── Cliente.java
│               ├── Animal.java
│               ├── Veterinario.java
│               ├── Agendamento.java
│               ├── Consulta.java
│               ├── VacinaAplicada.java
│               └── Pagamento.java
├── README.md
└── .gitignore
```

## Como executar no Windows (PowerShell)

É necessário ter o JDK 17 ou superior instalado.

Na pasta principal do projeto, execute:

```powershell
javac -encoding UTF-8 -d out src/com/animalslife/model/*.java src/com/animalslife/Main.java
java -cp out com.animalslife.Main
```

## Fluxo sugerido para testar

1. Cadastre um cliente.
2. Cadastre um animal e informe o ID do cliente.
3. Cadastre um veterinário.
4. Crie um agendamento usando os IDs do animal e do veterinário.
5. Registre a consulta pelo ID do agendamento.
6. Registre uma ou mais vacinas para o animal.
7. Registre o pagamento da consulta.
8. Utilize a opção de listagem para consultar os registros.

Datas devem ser digitadas no formato `AAAA-MM-DD` e horários no formato `HH:MM`.

## Limitações desta versão

- Os dados ficam em memória e são perdidos ao encerrar o programa.
- Não há banco de dados, interface gráfica, API ou autenticação.
- As validações são didáticas e não substituem validações de um sistema real.
- O sistema permite um único pagamento por consulta nesta versão.

## Próximas evoluções

- Persistência com JDBC e MySQL.
- Operações de edição, exclusão e cancelamento.
- Separação das regras de negócio em classes de serviço.
- Testes automatizados com JUnit.
- Interface web em uma etapa futura, depois de estudar as tecnologias necessárias.

## Objetivo de aprendizagem

O projeto foi desenvolvido para praticar Java e POO com um domínio realista, além de relacionar as classes do código às entidades, atributos, chaves e cardinalidades estudadas na modelagem de banco de dados.
