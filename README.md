# 🎬 Cinema Support — Sistema de Gerenciamento de Chamados Técnicos

<p align="center">
  <strong>Transformando problemas reais de suporte técnico em soluções através da programação.</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-25-orange?style=for-the-badge&logo=openjdk" alt="Java 25">
  <img src="https://img.shields.io/badge/Status-Em%20Desenvolvimento-yellow?style=for-the-badge" alt="Em desenvolvimento">
  <img src="https://img.shields.io/badge/Backend-Java-blue?style=for-the-badge&logo=java" alt="Java Backend">
</p>

---

## 📌 Sobre o projeto

O **Cinema Support** é um projeto pessoal desenvolvido em Java, com o objetivo de criar um sistema para gerenciamento e organização de chamados técnicos em cinemas.

A ideia surgiu a partir da minha experiência profissional com suporte técnico no setor cinematográfico, onde identifiquei a necessidade de melhorar a organização, classificação e acompanhamento das solicitações de suporte.

Em ambientes onde diferentes cinemas podem apresentar problemas técnicos simultaneamente, uma boa organização dos chamados é fundamental para facilitar a tomada de decisões e priorizar os atendimentos.

O sistema busca representar esse cenário através de regras de negócio e uma estrutura orientada a objetos.

## 🎯 Objetivos

- Desenvolver uma aplicação baseada em uma necessidade real do mercado.
- Aplicar conceitos de Programação Orientada a Objetos.
- Desenvolver regras de negócio utilizando Java.
- Trabalhar com validações e tratamento de exceções.
- Construir uma base sólida para futuras implementações com Spring Boot e banco de dados.
- Evoluir continuamente as boas práticas de desenvolvimento Back-end.

## 🛠️ Tecnologias e conceitos utilizados

| Tecnologia / Conceito | Aplicação |
|---|---|
| Java 25 | Linguagem principal |
| POO | Organização e modelagem do sistema |
| Encapsulamento | Proteção e controle dos atributos |
| Construtores | Inicialização dos objetos |
| Getters e Setters | Controle de acesso e validação |
| LocalDateTime | Registro da data e hora dos chamados |
| Tratamento de exceções | Controle de entradas inválidas |
| Regras de negócio | Controle de status e integridade dos dados |

## 🏗️ Estrutura do sistema

O projeto utiliza entidades que representam os principais elementos envolvidos no processo de atendimento técnico.

### Principais entidades

| Classe | Responsabilidade |
|---|---|
| `Cinema` | Representa o cinema e sua localização. |
| `Sala` | Armazena informações da sala e seus equipamentos. |
| `Contato` | Representa a pessoa responsável pela abertura do chamado. |
| `Tecnico` | Representa o profissional responsável pelo atendimento. |
| `Chamado` | Centraliza as informações e o gerenciamento das solicitações. |

### 🔄 Fluxo de funcionamento

1. Um contato representa o responsável pela solicitação.
2. O chamado registra o problema técnico informado.
3. O sistema associa o chamado ao cinema e à respectiva sala.
4. São registradas informações sobre o impacto do problema na sessão.
5. O chamado possui um status que acompanha seu andamento.
6. Um técnico pode ser associado ao atendimento conforme as regras estabelecidas.

## ⚙️ Regras de negócio

Uma das principais preocupações do desenvolvimento é garantir a integridade das informações e evitar alterações inconsistentes.

Atualmente, o sistema contempla regras como:

- Um chamado é criado automaticamente com o status `AGUARDANDO`.
- Chamados em atendimento precisam possuir um técnico responsável.
- Chamados resolvidos precisam possuir um técnico responsável.
- Chamados aguardando visita podem permanecer sem técnico associado.
- Um chamado com status `RESOLVIDO` não pode sofrer novas alterações de status.
- Informações obrigatórias passam por validações para impedir valores nulos ou vazios.

### 📋 Status dos chamados

| Status | Descrição |
|---|---|
| `AGUARDANDO` | Chamado registrado, aguardando atendimento. |
| `EM_ATENDIMENTO` | Chamado em processo de resolução. |
| `AGUARDANDO_VISITA` | Necessita de atendimento presencial. |
| `RESOLVIDO` | Problema solucionado. |

## 💻 Como executar o projeto

### Pré-requisitos

- Java JDK 25 ou superior compatível.
- IntelliJ IDEA ou outra IDE de sua preferência.
- Git instalado.

### Clonar o repositório

```bash
git clone https://github.com/SEU-USUARIO/cinema-support.git
```

Entre na pasta do projeto:

```bash
cd cinema-support
```

Abra o projeto na sua IDE e execute a classe principal.

> Observação: substitua `SEU-USUARIO` pelo seu nome de usuário do GitHub.

## 🚀 Próximas implementações

O Cinema Support está em desenvolvimento e possui uma proposta de evolução contínua.

As próximas etapas planejadas incluem:

- [ ] Implementação de banco de dados PostgreSQL.
- [ ] Persistência de dados utilizando Spring Data JPA.
- [ ] Desenvolvimento de API REST com Spring Boot.
- [ ] Implementação de endpoints para
