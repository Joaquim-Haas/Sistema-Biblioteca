# 📚 Sistema de Biblioteca 

Projeto de um sistema de gerenciamento de biblioteca desenvolvido em **Java**, focado em aplicar conceitos de Programação Orientada a Objetos (POO) e organização em camadas que aprendi com a playlist do DevDojo.

## 🚀 O que o sistema faz?
Atualmente, o sistema permite o cadastro, listagem e exclusão de:
* **Livros** (Nome, Gênero, Preço de Empréstimo)
* **Clientes** (Nome, CPF, Data de Nascimento)
* **Funcionários** (Nome, CPF, Cargo, Salário)

## 🏗️ Estrutura do Projeto
O código foi refatorado para seguir boas práticas de divisão de responsabilidades:
* **Domain**: Classes base com Herança e Polimorfismo.
* **Repository**: Manipulação de dados e lógica de arrays (CRUD).
* **Service**: Validações e regras de negócio.
* **Main**: Interface de usuário via terminal.

## 🛠️ Tecnologias
* Java JDK 21+
* Git/SSH para controle de versão.

## 📝 Status
- [x] Cadastro e Listagem.
- [x] Exclusão com reordenação de array.
- [x] Refatoração para Service Pattern.
- [x] Edição de dados.

## 🔃 Como obter o projeto

Você pode baixar o código fonte ou clonar o repositório diretamente:

> ### 📥 [Clique aqui para baixar o .zip](https://github.com/Joaquim-Haas/Sistema-Biblioteca/archive/refs/heads/main.zip)

### 💻 Clonando via Terminal
```bash
git clone [https://github.com/Joaquim-Haas/Sistema-Biblioteca.git](https://github.com/Joaquim-Haas/Sistema-Biblioteca.git)
```