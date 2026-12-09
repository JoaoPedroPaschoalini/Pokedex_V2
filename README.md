# Pokédex App — Jetpack Compose

Aplicativo Android desenvolvido em Kotlin e **Jetpack Compose** que consome dados da **PokeAPI** para listar Pokémon, exibir detalhes técnicos (tipos, altura, peso e principais ataques) e permitir que o treinador salve favoritos, apelidos, nível e anotações de batalha localmente no dispositivo.

---

## 🎯 Objetivo e Funcionalidades

* **Catálogo Interativo:** Listagem dos Pokémon com busca em tempo real por nome, número ou apelido e filtro de favoritos.
* **Detalhes do Pokémon:** Exibição da arte oficial, tipos, medidas (altura e peso) e os 10 principais ataques de cada Pokémon.
* **Registro do Treinador (Persistência Local):** Formulário com validação de campos para salvar apelidos, nível atual (1 a 100) e estratégias no banco de dados local, mantendo os dados salvos mesmo após fechar o aplicativo.
* **Gerenciamento de Estados e Navegação:** Arquitetura reativa com `StateFlow`, tratamento visual para estados de carregamento, erro, lista vazia e sucesso, e navegação tipada em *Single Activity* utilizando **Navigation 3**.

---
## Como Rodar o Projeto Localmente

Siga o passo a passo abaixo para baixar ou clonar e executar o aplicativo na sua máquina:

## 📋 Pré-requisitos

Antes de começar, certifique-se de ter instalado em sua máquina:

* **Android Studio** (versão Ladybug 2024.2.1 ou superior recomendada)
* **JDK 17** ou superior (já embutido no Android Studio)
* **Android SDK** com API Level 24 (mínimo) até API Level 35/36
* Conexão com a internet para consultar os dados e imagens da PokeAPI

## Passo a Passo

## Opção A: Baixando o arquivo ZIP

1. No topo da página do GitHub, clique no botão verde "< > Code" e depois em "Download ZIP".
2. Extraia o arquivo ".zip" baixado em uma pasta do seu computador.
3. Abra o Android Studio.
4. Clique em *Open* (ou *File > Open*) e selecione a pasta que você acabou de extrair.
5. Caso não consiga rodar o aplicativo ou caso os gradles não tenham dado sync pode ser que tenha selecionado a pasta anterior a pasta que contém as configurações do projeto
6. nesse caso feche o projeto e abra a pasta que contenha o arquivo build.gradle o android studio precisa enxergar o arquivo build.gradle (ou build.gradle.kts) na pasta selecionada para reconhecer que é um projeto Android


## Opção B: Clonando via Git terminal

1. No topo da página do GitHub, clique no botão verde "< > Code" Na aba HTTPS, copie o link https://github.com/JoaoPedroPaschoalini/Pokedex_v1
2. Clonar o repositório
Abra o terminal e execute:
```bash
git clone [https://github.com/JoaoPedroPaschoalini/Pokedex_V2.git](https://github.com/JoaoPedroPaschoalini/Pokedex_V2.git)
cd Pokedex_V2

3. Abra o Android Studio e na tela inicial (Welcome to Android Studio), clique em Open (ou no menu superior: File > Open),
   Navegue até a pasta onde você clonou o repositório e selecione a pasta do projeto,
   certifique-se de selecionar a pasta que possui o build.gradle (ou build.gradle.kts) e clique em OK / Open.
