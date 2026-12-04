# 🎵 FestivalHulb

![FestivalHulb](assets/banner-festivalhulb.png)

**Sistema Integrado de Gestão de Festivais e Apresentações Musicais**

O FestivalHulb é um sistema desenvolvido em Java com integração ao banco de dados PostgreSQL, com o objetivo de facilitar o gerenciamento de festivais musicais e suas operações.

A aplicação permite centralizar informações sobre festivais, artistas, participantes, palcos, ingressos e apresentações musicais, oferecendo funcionalidades de cadastro, consulta e gerenciamento de dados.

O projeto foi desenvolvido como atividade acadêmica, aplicando conceitos de programação orientada a objetos, acesso a banco de dados e organização em camadas.

---

## 🚀 Tecnologias utilizadas

- **Java:** desenvolvimento da aplicação.
- **PostgreSQL:** gerenciamento do banco de dados.
- **JDBC:** comunicação entre Java e PostgreSQL.
- **Maven:** gerenciamento de dependências.
- **Eclipse IDE:** ambiente de desenvolvimento.

## ⚙️ Funcionalidades

- Cadastro e consulta de festivais.
- Cadastro e consulta de artistas e bandas.
- Cadastro e consulta de participantes.
- Cadastro e consulta de palcos.
- Gerenciamento de participações.
- Compra e consulta de ingressos.
- Gerenciamento de apresentações musicais.
- Consulta da programação dos festivais.
- Emissão de relatórios e informações financeiras.

## 📂 Estrutura do projeto

```text
FestivalHulb/
│
├── database/
│   └── FestivalHub_banco.sql
│
├── assets/
│   └── banner-festivalhulb.png
│
├── src/
│   └── main/
│       └── java/
│           └── br/
│               └── com/
│                   └── festival/
│                       ├── application/
│                       ├── connection/
│                       ├── dao/
│                       └── model/
│
├── pom.xml
├── .gitignore
└── README.md
```

### Organização dos pacotes

| Pacote | Responsabilidade |
|---|---|
| `application` | Ponto de entrada e interação com o usuário. |
| `connection` | Gerenciamento da conexão com o PostgreSQL. |
| `dao` | Operações de acesso e manipulação dos dados. |
| `model` | Classes que representam os objetos e dados do sistema. |

## 🗄️ Banco de dados

O projeto utiliza PostgreSQL para armazenar e gerenciar as informações.

O script SQL completo está disponível no diretório:

`database/FestivalHub_banco.sql`

Para configurar o banco:

1. Instale o PostgreSQL.
2. Crie um banco de dados para o FestivalHulb.
3. Execute o script SQL disponibilizado neste repositório.
4. Configure os dados de conexão na classe `ConectaBD`.
5. Execute a aplicação Java.

## ▶️ Como executar o projeto

**Pré-requisitos:**

- Java JDK 8 ou superior.
- PostgreSQL instalado.
- Eclipse IDE ou outra IDE compatível.
- Maven.

**Executando:**

1. Clone este repositório:

```bash
git clone https://github.com/alissondev94/FestivalHulb.git
```

2. Importe o projeto Maven na IDE.
3. Configure o banco de dados PostgreSQL.
4. Verifique as configurações de conexão na classe `ConectaBD`.
5. Aguarde o Maven carregar as dependências.
6. Execute a classe `Main.java`.

## 👨‍💻 Desenvolvedores

**Alisson Oliveira Da Paixão e Gabriel Oliveira Lenidas**

Projeto acadêmico desenvolvido para aplicar conhecimentos de Engenharia de Software, Java e Banco de Dados.

---

**FestivalHulb — Gestão e organização de festivais musicais.** 🎶