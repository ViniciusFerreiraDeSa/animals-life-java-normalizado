# Animals Life — Sistema de Gestão de Clínica Veterinária

Projeto de estudo desenvolvido em **Java puro**, sem Spring Boot e sem bibliotecas externas. O objetivo é praticar Programação Orientada a Objetos (POO) criando uma aplicação de console para representar os processos básicos de uma clínica veterinária.

## Objetivo

O Animals Life organiza informações de clientes, animais, veterinários, agendamentos, consultas e pagamentos. A aplicação simula o fluxo básico de uma clínica: cadastrar o responsável e o animal, marcar uma consulta, registrar o atendimento e lançar o pagamento.

## Funcionalidades

- Cadastro de clientes.
- Cadastro de animais vinculados a um cliente.
- Cadastro de veterinários.
- Agendamento de consultas com data e horário.
- Verificação simples para evitar dois agendamentos no mesmo horário para o mesmo veterinário.
- Registro de sintomas, diagnóstico e tratamento após o atendimento.
- Atualização do status do agendamento para **Concluído**.
- Registro de pagamentos como pago ou pendente.
- Listagem dos registros cadastrados.

## Tecnologias e recursos utilizados

- **Java 17 ou superior** — linguagem utilizada no projeto.
- **Programação Orientada a Objetos (POO)** — classes, objetos, atributos, métodos, encapsulamento e construtores.
- **ArrayList / List** — armazenamento temporário dos registros durante a execução.
- **Scanner** — leitura das informações digitadas no terminal.
- **LocalDate e LocalTime** — representação de datas e horários.
- **Stream API** — verificação de conflito de horário nos agendamentos.
- **Git e GitHub** — podem ser utilizados para versionamento e publicação do projeto.

> Não foi utilizado Spring Boot, banco de dados ou dependências externas. O foco é demonstrar os fundamentos de Java de forma simples e que possa ser explicada por quem está iniciando no desenvolvimento back-end.

## Organização do projeto

```text
animals-life-java/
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
│               └── Pagamento.java
└── README.md
```

### Responsabilidade das classes

| Classe | Responsabilidade |
|---|---|
| `Cliente` | Guarda nome, CPF e telefone do responsável. |
| `Animal` | Guarda os dados do animal e o ID do cliente responsável. |
| `Veterinario` | Guarda os dados profissionais do veterinário. |
| `Agendamento` | Representa a data, o horário, o animal, o veterinário e o status. |
| `Consulta` | Guarda sintomas, diagnóstico e tratamento registrados. |
| `Pagamento` | Guarda valor, forma de pagamento e situação. |
| `Main` | Exibe o menu e coordena as operações do sistema. |

## Como executar

### Pré-requisito

Instale o **JDK 17 ou superior**. Para conferir se o Java está instalado, abra o terminal e execute:

```bash
java -version
javac -version
```

### Windows (PowerShell)

Abra o terminal na pasta raiz do projeto e execute:

```powershell
javac -encoding UTF-8 -d out src/com/animalslife/model/*.java src/com/animalslife/Main.java
java -cp out com.animalslife.Main
```

### Linux ou macOS

Na pasta raiz do projeto, execute:

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/com/animalslife/model/*.java src/com/animalslife/Main.java
java -cp out com.animalslife.Main
```

## Exemplo de utilização

1. Escolha `1` e cadastre um cliente.
2. Escolha `2` e cadastre um animal informando o ID do cliente.
3. Escolha `3` e cadastre um veterinário.
4. Escolha `4` e agende uma consulta usando os IDs cadastrados.
5. Escolha `5` e registre o atendimento, informando sintomas, diagnóstico e tratamento.
6. Escolha `6` e registre o pagamento.
7. Escolha `7` para consultar os registros.

Use a data no formato `AAAA-MM-DD` (por exemplo, `2026-12-10`) e o horário no formato `HH:MM` (por exemplo, `14:30`).

## Conceitos de programação praticados

- **Classes e objetos:** cada entidade do sistema é representada por uma classe.
- **Encapsulamento:** os atributos são privados e acessados por métodos `get`.
- **Construtores:** inicializam os objetos com seus dados.
- **Listas:** `ArrayList` permite armazenar vários objetos durante a execução.
- **Relacionamentos por identificador:** o animal guarda o ID do cliente, e o agendamento guarda os IDs do animal e do veterinário.
- **Condicionais e laços:** controlam o menu e as validações.
- **Métodos:** separam as tarefas em partes menores.
- **Tratamento de exceções:** evita que entradas numéricas ou datas inválidas encerrem inesperadamente a aplicação.

## Limitações conhecidas

Esta é uma primeira versão didática:

- Os dados ficam somente na memória e são apagados quando o programa é encerrado.
- Não há login ou controle de permissões por perfil.
- Não há integração com banco de dados.
- Não há interface gráfica ou aplicação web.
- As validações são básicas e não substituem regras de um sistema real.

## Próximas melhorias

- Persistir os dados em arquivos ou integrar um banco de dados relacional, como MySQL.
- Implementar edição e exclusão de cadastros.
- Criar cancelamento de agendamentos.
- Melhorar as validações de CPF, CRMV e horários.
- Separar as regras de negócio em classes de serviço.
- Criar testes automatizados com JUnit quando esse conteúdo for estudado.

## Observação para o portfólio

Este projeto foi desenvolvido com foco em aprendizado e prática dos fundamentos de Java e POO. As funcionalidades e limitações estão descritas para deixar claro o que a aplicação realmente implementa.
