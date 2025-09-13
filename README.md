# Sistema de Cadastro de Alunos e Cursos

Este é um sistema de cadastro desenvolvido em Java que permite gerenciar alunos e cursos em uma instituição de ensino.

## Funcionalidades

O sistema possui as seguintes funcionalidades:

### Gerenciamento de Cursos
- Cadastrar novo curso
- Consultar curso por ID
- Atualizar dados do curso
- Excluir curso
- Listar todos os cursos

### Gerenciamento de Alunos
- Cadastrar novo aluno
- Consultar aluno por ID
- Atualizar dados do aluno
- Excluir aluno
- Listar todos os alunos

## Requisitos

- Java 11 ou superior
- Maven
- SQLite (banco de dados embutido)

## Como executar

1. Clone o repositório
2. Navegue até a pasta do projeto
3. Execute o comando: `mvn clean install`
4. Execute o comando: `mvn exec:java -Dexec.mainClass="com.escola.Main"`

## Estrutura do Projeto

O projeto está organizado nas seguintes camadas:

- `model`: Classes de domínio (Pessoa, Aluno, Curso)
- `dao`: Classes de acesso a dados
- `service`: Classes de serviço com regras de negócio
- `Main`: Classe principal com interface de usuário

## Banco de Dados

O sistema utiliza SQLite como banco de dados, que é criado automaticamente na primeira execução.
As tabelas são:

- `cursos`: Armazena informações dos cursos
- `alunos`: Armazena informações dos alunos, com relacionamento para cursos

## Contribuição

Sinta-se à vontade para contribuir com melhorias através de pull requests. 