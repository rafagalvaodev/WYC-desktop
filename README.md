# WYC Desktop

Aplicação desktop em Java/Swing para um fluxo simples de gestão de saúde, com telas de inicial, login, cadastro, recuperação e perfil.

## Funcionalidades

- Tela inicial com navegação para login e cadastro
- Cadastro de usuário com persistência em MySQL
- Login com validação no banco
- Tela de recuperação de conta
- Tela de perfil com dados do usuário autenticado

## Tecnologias

- Java 25
- Swing
- Apache Ant / NetBeans
- MySQL
- MySQL Connector/J 9.7.0

## Requisitos

- JDK 25
- MySQL Server rodando localmente
- Banco `wyc_saude`
- Tabela `usuarios`

## Banco de dados

O projeto se conecta em `jdbc:mysql://localhost:3306/wyc_saude` usando `root` e a senha configurada em `src/dao/Conexao.java`.

Crie ao menos a tabela abaixo:

```sql
CREATE DATABASE IF NOT EXISTS wyc_saude;

USE wyc_saude;

CREATE TABLE IF NOT EXISTS usuarios (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(100) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  senha VARCHAR(100) NOT NULL,
  cargo VARCHAR(50) NOT NULL
);
```

## Como executar

### Pelo NetBeans

1. Abra o projeto no NetBeans.
2. Confirme o caminho do driver MySQL em `nbproject/project.properties`.
3. Execute a classe principal `etapa4.Etapa4`.

### Pela linha de comando

```bash
ant clean build
java -jar dist/Etapa4.jar
```

## Estrutura

- `src/etapa4` - classe principal
- `src/view` - telas Swing
- `src/dao` - acesso ao banco
- `src/model` - entidades do domínio

## Observações

- O login e o cadastro usam a tabela `usuarios`.
- A tela de recuperação ainda exibe apenas mensagem informativa.
- O perfil mostra os dados do usuário autenticado.
