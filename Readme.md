# Sistema de Streaming de Musica

Projeto desenvolvido na disciplina de Programacao Orientada a Objetos.
Evolucao incremental ao longo de 6 checkpoints, aplicando os conceitos
fundamentais de POO em Java.

---

## Funcionalidades

- Cadastro e busca de musicas (por titulo, artista ou genero)
- Dois tipos de usuario: Free (gratuito) e Premium (pago)
- Playlists personalizadas criadas pelo usuario
- Playlists automaticas geradas pelo sistema (top, recomendadas, recentes)
- Sistema multi-usuario com login
- Reproducao de musicas e playlists
- Download de musicas (exclusivo Premium)
- Historico de reproducao por usuario
- Anuncios periodicos para usuarios Free
- Estatisticas do sistema por tipo de usuario

---

## Arquitetura

### Pacotes

```
src/
br/com/streaming/
    modelo/         - Classes de dominio (Musica, Playlist, Usuario e subclasses)
    servico/        - Interfaces e servicos (Reproduzivel, Baixavel, GeradorRecomendacoes)
    util/           - Utilitarios reutilizaveis (Validador, FormatadorTempo)
    principal/      - Ponto de entrada (StreamingMusica.java)
```

### Conceitos de POO aplicados

| Conceito          | Onde foi aplicado                                              |
|-------------------|----------------------------------------------------------------|
| Encapsulamento    | Atributos private/protected com getters e setters validados   |
| Heranca           | UsuarioFree e UsuarioPremium estendem Usuario                 |
|                   | PlaylistAutomatica estende Playlist                           |
|                   | Musica e Playlist estendem ItemReproducao                     |
| Polimorfismo      | ArrayList<Usuario> armazena Free e Premium                    |
|                   | reproduzirMusica() e reproduzir() com comportamentos distintos|
|                   | instanceof e casting para acessar comportamentos especificos  |
| Interfaces        | Reproduzivel implementada por Musica e Playlist               |
|                   | Baixavel implementada por UsuarioPremium                      |
| Classe abstrata   | ItemReproducao como base de Musica e Playlist                 |
| Pacotes           | Codigo organizado em br.com.streaming.*                       |
| Construtores      | Padrao e parametrizados, sobrecarga, this() e super()         |
| Modificadores     | private, protected, public, final (validarEmail)              |

### Hierarquia de classes

```
ItemReproducao (abstrata, implements Reproduzivel)
    Musica
    Playlist
        PlaylistAutomatica

Usuario
    UsuarioFree
    UsuarioPremium (implements Baixavel)
```

### Interfaces

- **Reproduzivel**: contrato de reproducao (reproduzir, pausar, parar, getDuracaoTotal)
  - Implementada por: Musica, Playlist (via ItemReproducao)
- **Baixavel**: contrato de download (baixar, removerDownload, estaBaixada, getTamanhoBaixados)
  - Implementada por: UsuarioPremium

---

## Como Executar

### Pre-requisito

- Java JDK 8 ou superior instalado
- Terminal (CMD, PowerShell ou bash)

### Compilacao

```bash
# A partir da pasta raiz do projeto (onde esta o src/)
mkdir out
javac -encoding UTF-8 -sourcepath src -d out src/br/com/streaming/principal/StreamingMusica.java
```

### Execucao

```bash
java -cp out br.com.streaming.principal.StreamingMusica
```

### Fluxo basico de uso

1. Criar um usuario (Free ou Premium)
2. Fazer login
3. Acessar "Minha conta"
4. Cadastrar musicas ou usar as musicas de teste
5. Reproduzir musicas, criar playlists, gerar playlists automaticas

---

## Autor

- Nome: Wendell Rodrigues Macedo
- RA: 42900905
- Curso: Ciencias da Computação

---

## Historico de Checkpoints

| CP  | Tema                              | Branch      | Tag             |
|-----|-----------------------------------|-------------|-----------------|
| CP1 | Introducao e estrutura basica     | cp1         | cp1-entrega     |
| CP2 | Classes, atributos e metodos      | cp2         | cp2-entrega     |
| CP3 | Encapsulamento e construtores     | cp3         | cp3-entrega     |
| CP4 | Heranca, sobrecarga e sobrescrita | cp4         | cp4-entrega     |
| CP5 | Polimorfismo e classes abstratas  | cp5         | cp5-entrega     |
| CP6 | Interfaces e versao final         | cp6         | cp6-entrega     |