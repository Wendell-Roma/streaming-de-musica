# 🎵 Sistema de Streaming de Música

Projeto desenvolvido como atividade acadêmica (CP2) para a disciplina de Programação Orientada a Objetos da **Universidade Braz Cubas**.

---

## 📋 Sobre o Projeto

Sistema de streaming de música desenvolvido em **Java**, com interface via terminal (console). O sistema permite gerenciar um catálogo de músicas e as playlists de um usuário, simulando funcionalidades básicas de plataformas como Spotify e Deezer.

---

## ⚙️ Funcionalidades

### Catálogo de Músicas
- Cadastrar nova música (título, artista, duração e gênero)
- Listar todas as músicas do catálogo
- Buscar música por título
- Buscar músicas por artista
- Buscar músicas por gênero
- Exibir estatísticas (total de músicas, duração total/média e gênero predominante)

### Playlists
- Criar nova playlist
- Listar playlists do usuário
- Adicionar música a uma playlist
- Remover música de uma playlist
- Visualizar músicas de uma playlist com duração total

---

## 🗂️ Estrutura do Projeto

```
streaming-de-musica/
│
├── Musica.java           # Classe que representa uma música (título, artista, duração, gênero)
├── Playlist.java         # Classe que representa uma playlist de músicas
├── Usuario.java          # Classe que representa o usuário e suas playlists
└── StreamingMusica.java  # Classe principal com o menu interativo e lógica do sistema
```

---

## 🛠️ Tecnologias Utilizadas

- **Java** (versão 8 ou superior)
- Paradigma de **Programação Orientada a Objetos (POO)**
- `ArrayList` para gerenciamento de listas dinâmicas
- `Scanner` para entrada de dados via console

---

## ▶️ Como Executar

### Pré-requisitos

- JDK 8 ou superior instalado
- Terminal ou prompt de comando

### Passos

1. Clone o repositório:
   ```bash
   git clone https://github.com/Wendell-Roma/streaming-de-musica.git
   cd streaming-de-musica
   ```

2. Compile todos os arquivos Java:
   ```bash
   javac *.java
   ```

3. Execute o sistema:
   ```bash
   java StreamingMusica
   ```

---

## 🎮 Como Usar

Ao iniciar o sistema, um menu interativo será exibido no terminal:

```
==================================================
🎵 SISTEMA DE STREAMING DE MÚSICA 🎵
==================================================
-- CATÁLOGO --
1. Cadastrar música
2. Listar todas as músicas
3. Buscar música por título
4. Buscar músicas por artista
5. Buscar músicas por gênero
6. Exibir estatísticas
-- PLAYLISTS --
7. Criar playlist
8. Listar minhas playlists
9. Adicionar música a uma playlist
10. Remover música de uma playlist
11. Ver músicas de uma playlist
0. Sair
==================================================
```

O sistema já inicia com 3 músicas de exemplo no catálogo e 2 playlists criadas para o usuário padrão.

### Gêneros disponíveis
`Pop` · `Rock` · `Jazz` · `Eletrônica` · `Hip-Hop` · `Clássica`

---

## 📚 Conceitos de POO Aplicados

- **Encapsulamento** — atributos privados com acesso via getters
- **Abstração** — cada classe representa um conceito do domínio (Música, Playlist, Usuário)
- **Responsabilidade única** — cada classe possui responsabilidades bem definidas
- **Reutilização** — objetos `Musica` são compartilhados entre o catálogo e as playlists

---

## 👤 Autor

**Wendell Roma**  
Estudante de Ciência da Computação — Universidade Braz Cubas  
[GitHub](https://github.com/Wendell-Roma)

---

> Projeto acadêmico — CP2 · Universidade Braz Cubas
