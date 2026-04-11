# 📚 Biblioteca Digital em Java

Sistema de gerenciamento de biblioteca desenvolvido em Java com conceitos de **Programação Orientada a Objetos**.

## ✨ Funcionalidades

- Cadastro de usuários: **Alunos** e **Professores**
- Cadastro de materiais: **Livros**, **Revistas** e **Ebooks**
- Realização e controle de **empréstimos**
- Devolução com **cálculo automático de multas** por atraso
- Listagem de usuários, materiais e empréstimos

## 🏛️ Arquitetura OOP

| Conceito | Implementação |
|----------|------------|
| **Interfaces** | `Exibivel`, `CalculavelMulta` |
| **Classes Abstratas** | `Usuario`, `Material` |
| **Herança** | Aluno/Professor herdam de Usuario; Livro/Revista/Ebook herdam de Material |
| **Encapsulamento** | Atributos privados com getters/setters |
| **Polimorfismo** | Métodos abstratos implementados nas subclasses |

## 👥 Tipos de Usuários

| Tipo | Limite | Prazo | Multa/dia |
|------|--------|-------|-------|
| **Aluno** | 3 empréstimos | 7 dias | R$ 2,50 |
| **Professor** | 5 empréstimos | 14 dias | R$ 1,00 |

## 📦 Materiais

- **Livro** → Atributo: `autor`
- **Revista** → Atributo: `edição`
- **Ebook** → Atributos: `formato`, `tamanhoArquivo`

## 🚀 Como Usar

```bash
# Compilar todos os arquivos
javac *.java

# Executar a aplicação
java Main
```

## 📋 Regras do Sistema

- ✓ Não emprestar sem exemplar disponível
- ✓ Respeitar limite de empréstimos por usuário
- ✓ Data de devolução calculada por tipo de usuário
- ✓ Multa = dias atrasados × valor diário
- ✓ Impedir devoluções duplicadas

---

**Repositório:** git@github.com:victoriamariaandrade/Atividade-Biblioteca-Digital-em-Java.git
