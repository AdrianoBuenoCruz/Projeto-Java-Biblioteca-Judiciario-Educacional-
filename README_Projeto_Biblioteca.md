# 📚 Projeto Biblioteca

Este é um sistema de gerenciamento de biblioteca desenvolvido em Java, com interface gráfica utilizando Swing e estrutura de projeto para o NetBeans. O sistema permite gerenciar livros, colaboradores e autenticação de usuários.

## 🗂 Funcionalidades

- Login de usuário
- Cadastro de colaboradores
- Cadastro de livros
- Interface gráfica amigável com Java Swing
- Estrutura MVC com DAO
- Armazenamento via conexão a banco de dados (necessário configurar)

## 📁 Estrutura do Projeto

```plaintext
Projeto_Biblioteca/
├── src/
│   ├── ferramentas/
│   ├── imagens/
│   ├── modelos/
│   ├── persistencia/
│   └── Visao/
├── nbproject/
├── manifest.mf
├── build.xml
```

## 🚀 Como Executar

1. Abra o NetBeans IDE.
2. Vá em **Arquivo > Abrir Projeto**.
3. Selecione a pasta `Projeto_Biblioteca` e clique em **Abrir como Projeto**.
4. Configure a conexão com o banco de dados em `ConexaoBD.java`, se necessário.
5. Execute o projeto clicando no botão ▶️ **Executar Projeto**.

## 🛠 Requisitos

- Java JDK 8 ou superior
- NetBeans IDE
- (Opcional) Servidor de banco de dados como MySQL

## 🧑‍💻 Estrutura de Pacotes

- `ferramentas`: conexão com banco de dados
- `modelos`: classes Java que representam os dados (Livro, Colaborador)
- `persistencia`: classes DAO para persistência no banco
- `Visao`: telas Swing do sistema

## 📌 Observações

- O projeto utiliza arquivos `.form` e `.java` para construir interfaces no editor visual do NetBeans.
- As imagens da interface estão na pasta `src/imagens/`.

## 📄 Licença

Este projeto é de uso educacional e livre para modificações.
