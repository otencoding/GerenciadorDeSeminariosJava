<<<<<<< HEAD
# GerenciadorDeSeminariosJava
Exercicio de associação em java.
=======
# Gerenciador de Seminários

Projeto desenvolvido em **Java** como exercício prático de **Programação Orientada a Objetos (POO)**, com foco em **associação entre classes** (relacionamentos `1:1`, `1:N` e `N:1`), encapsulamento e construtores.

## Objetivo

O sistema gerencia seminários conectando quatro entidades principais: **Seminário**, **Aluno**, **Professor** e **Local**, respeitando as seguintes regras de negócio:

- Um **aluno** pode estar inscrito em apenas um seminário.
- Um **seminário** pode ter nenhum ou vários alunos.
- Um **professor** pode ministrar vários seminários.
- Um **seminário** deve obrigatoriamente ter um local.

## Estrutura do Projeto

```text
src/
├── domain/
│   ├── Aluno.java       # Representa o estudante (nome, idade e seminário)
│   ├── Local.java       # Representa o endereço onde ocorrerá o seminário
│   ├── Professor.java   # Representa o professor (nome, especialidade e seminários)
│   └── Seminario.java   # Representa o seminário (título, alunos e local)
└── main/
    └── GerenciadorDeSeminario.java  # Classe principal para instanciar e testar os objetos
```

## Conceitos Praticados

- **Encapsulamento:** atributos privados (`private`) com acesso controlado via `getters` e `setters`.
- **Associação de Objetos:** uso de referências diretas e arrays de objetos (`Aluno[]`, `Seminario[]`) para modelar os relacionamentos.
- **Construtores e Sobrecarga:** inicialização de entidades obrigatórias e opcionais.
- **Tratamento de `null` e arrays vazios:** verificação defensiva no método `print()` da classe `Professor` para evitar `NullPointerException`.

## Como Executar

1. Certifique-se de ter o **JDK** instalado (recomendado Java 21+).
2. Clone ou baixe este repositório e abra no **IntelliJ IDEA** (ou sua IDE de preferência).
3. Execute a classe `main.GerenciadorDeSeminario`.

### Exemplo de Saída

```text
--------------
Professor: Barba Branca
# Seminários cadastrados #
Onde achar o one piece
Rua das laranjeiras
** Alunos **
Aluno: Luffy
Idade: 17
```

## Tecnologias

- Java
>>>>>>> master
