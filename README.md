# 🚀 Sistema de Cadastro e Gerenciamento (CRUD) em Java

Este é um projeto desenvolvido com o objetivo de consolidar e praticar os fundamentos da **Orientação a Objetos (POO)** e a lógica de programação em Java. O sistema simula um gerenciamento de registros (CRUD completo) executado diretamente no terminal.

## 🎯 Objetivos de Aprendizado
O foco principal deste projeto foi dominar conceitos essenciais do Java puro, tais como:
* **Construtores:** Utilizados para garantir a criação correta e segura de objetos com todos os seus atributos preenchidos no momento da instanciação.
* **Encapsulamento:** Aplicação de modificadores de acesso (`private`) nos atributos da classe, controlando a leitura e a escrita através de métodos `get` e `set`.
* **Manipulação de Coleções:** Uso do `ArrayList` para armazenar, buscar e remover dados de forma dinâmica em memória.
* **Modularização:** Organização do código dividindo as responsabilidades em classes e métodos específicos para cada funcionalidade.

## ⚙️ Funcionalidades do Sistema
O sistema interage com o usuário através de um menu interativo no terminal, oferecendo as seguintes opções:
1.  **Adicionar:** Cadastra uma nova pessoa (Nome, Endereço, CPF, Telefone e Email) com validação para impedir CPFs duplicados.
2.  **Excluir:** Remove um registro com base no CPF informado.
3.  **Alterar:** Atualiza os dados de um cadastro existente, permitindo manter as informações antigas caso o campo seja deixado em branco.
4.  **Imprimir:** Busca e exibe os dados detalhados de uma pessoa específica através do CPF.
5.  **Imprimir todos:** Lista todos os registros atualmente salvos no sistema.
6.  **Ordenar:** Organiza a lista de cadastros dinamicamente em ordem alfabética utilizando a API de comparação do Java (`Comparator`).
7.  **Sair:** Encerra a execução do programa com segurança.

## 🛠️ Tecnologias Utilizadas
* **Linguagem:** Java (JDK 21)
* **IDE:** Visual Studio Code (VS Code)
* **Versionamento:** Git e GitHub

---
*Projeto desenvolvido como parte da minha trilha de estudos em desenvolvimento de software.*
