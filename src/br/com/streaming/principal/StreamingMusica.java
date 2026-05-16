package br.com.streaming.principal;

// Entrega CP6

import br.com.streaming.modelo.*;
import br.com.streaming.servico.GeradorRecomendacoes;
import java.util.ArrayList;
import java.util.Scanner;

public class StreamingMusica {

    static ArrayList<Musica> catalogo    = new ArrayList<>();
    static ArrayList<Usuario> usuarios   = new ArrayList<>();
    static Usuario usuarioLogado         = null;
    static Scanner scanner               = new Scanner(System.in);

    public static void main(String[] args) {
        adicionarMusicasTeste();

        int opcao;
        do {
            exibirMenuPrincipal();
            opcao = lerOpcao();
            processarMenuPrincipal(opcao);
        } while (opcao != 0);

        System.out.println("\nObrigado por usar o Sistema de Streaming! Ate logo!");
        scanner.close();
    }

    // =========================================================
    // Menu principal
    // =========================================================

    public static void exibirMenuPrincipal() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("         SISTEMA DE STREAMING DE MUSICA");
        System.out.println("=".repeat(50));

        if (usuarioLogado != null) {
            if (usuarioLogado instanceof UsuarioPremium) {
                UsuarioPremium p = (UsuarioPremium) usuarioLogado;
                System.out.println("Logado como: " + usuarioLogado.getNome()
                    + " [Premium - " + p.getPlano() + "]");
            } else {
                System.out.println("Logado como: " + usuarioLogado.getNome() + " [Free]");
            }
        } else {
            System.out.println("Nenhum usuario logado.");
        }

        System.out.println("=".repeat(50));
        System.out.println("1. Criar novo usuario");
        System.out.println("2. Login");
        System.out.println("3. Listar usuarios");
        System.out.println("4. Estatisticas do sistema");
        if (usuarioLogado != null) {
            System.out.println("5. Acessar minha conta");
        }
        System.out.println("0. Sair");
        System.out.println("=".repeat(50));
        System.out.print("Escolha: ");
    }

    public static void processarMenuPrincipal(int opcao) {
        switch (opcao) {
            case 1: criarUsuario();       break;
            case 2: fazerLogin();         break;
            case 3: listarUsuarios();     break;
            case 4: exibirEstatisticas(); break;
            case 5:
                if (usuarioLogado != null) menuConta();
                else System.out.println("Faca login primeiro!");
                break;
            case 0: break;
            default: System.out.println("Opcao invalida!");
        }
    }

    // =========================================================
    // Sistema multi-usuario
    // =========================================================

    public static void criarUsuario() {
        System.out.println("\n--- CRIAR USUARIO ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.println("\nTipo de conta:");
        System.out.println("1. Free");
        System.out.println("2. Premium");
        System.out.print("Escolha: ");
        int tipo = lerOpcao();

        try {
            if (tipo == 2) {
                System.out.println("\nEscolha o plano:");
                System.out.println("1. Mensal  (R$ 19,90/mes)");
                System.out.println("2. Anual   (R$ 199,00/ano)");
                System.out.println("3. Familiar (R$ 29,90/mes)");
                System.out.print("Escolha: ");
                int opcaoPlano = lerOpcao();

                String plano;
                switch (opcaoPlano) {
                    case 2:  plano = "Anual";    break;
                    case 3:  plano = "Familiar"; break;
                    default: plano = "Mensal";   break;
                }
                usuarios.add(new UsuarioPremium(nome, email, plano));
                System.out.println("Usuario Premium (" + plano + ") criado com sucesso!");
            } else {
                usuarios.add(new UsuarioFree(nome, email));
                System.out.println("Usuario Free criado com sucesso!");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar usuario: " + e.getMessage());
        }
    }

    public static void fazerLogin() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuario cadastrado. Crie um primeiro!");
            return;
        }
        listarUsuarios();
        System.out.print("\nEscolha o numero do usuario: ");
        int escolha = lerOpcao();
        if (escolha < 1 || escolha > usuarios.size()) {
            System.out.println("Opcao invalida!");
            return;
        }
        usuarioLogado = usuarios.get(escolha - 1);
        System.out.println("Login realizado: " + usuarioLogado.getNome());
    }

    public static void listarUsuarios() {
        System.out.println("\n--- USUARIOS CADASTRADOS ---");
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuario cadastrado.");
            return;
        }
        for (int i = 0; i < usuarios.size(); i++) {
            Usuario u = usuarios.get(i);
            if (u instanceof UsuarioPremium) {
                UsuarioPremium p = (UsuarioPremium) u;
                System.out.printf("  %d. %s (Premium - %s) | %d reproducoes%n",
                    i + 1, u.getNome(), p.getPlano(), u.getTotalReproducoes());
            } else if (u instanceof UsuarioFree) {
                UsuarioFree f = (UsuarioFree) u;
                System.out.printf("  %d. %s (Free) | %d reproducoes | %d/%d playlists%n",
                    i + 1, u.getNome(), u.getTotalReproducoes(),
                    u.getTotalPlaylists(), f.getLimitePlaylists());
            }
        }
    }

    // =========================================================
    // Menu da conta
    // =========================================================

    public static void menuConta() {
        int opcao;
        do {
            exibirMenuConta();
            opcao = lerOpcao();
            processarMenuConta(opcao);
        } while (opcao != 0);
    }

    public static void exibirMenuConta() {
        System.out.println("\n" + "=".repeat(50));
        if (usuarioLogado instanceof UsuarioPremium) {
            exibirMenuPremium();
        } else {
            exibirMenuFree();
        }
        System.out.println("=".repeat(50));
        System.out.print("Escolha: ");
    }

    private static void exibirMenuFree() {
        UsuarioFree f = (UsuarioFree) usuarioLogado;
        System.out.println("MENU FREE - Ola, " + f.getNome() + "!");
        System.out.println("-- CATALOGO --");
        System.out.println("1.  Cadastrar musica");
        System.out.println("2.  Listar musicas");
        System.out.println("3.  Buscar por titulo");
        System.out.println("4.  Buscar por artista");
        System.out.println("5.  Buscar por genero");
        System.out.println("-- MINHA CONTA --");
        System.out.println("6.  Reproduzir musica");
        System.out.println("7.  Ver historico");
        System.out.println("8.  Criar playlist (max. " + f.getLimitePlaylists() + ")");
        System.out.println("9.  Ver playlists");
        System.out.println("10. Adicionar musica a playlist");
        System.out.println("11. Remover musica da playlist");
        System.out.println("12. Reproduzir playlist");
        System.out.println("13. Meus detalhes");
        System.out.println("14. Ver planos Premium");
        System.out.println("-- PLAYLISTS AUTOMATICAS --");
        System.out.println("15. Gerar playlist automatica");
        System.out.println("0.  Voltar");
    }

    private static void exibirMenuPremium() {
        UsuarioPremium p = (UsuarioPremium) usuarioLogado;
        System.out.println("MENU PREMIUM (" + p.getPlano() + ") - Ola, " + p.getNome() + "!");
        System.out.println("-- CATALOGO --");
        System.out.println("1.  Cadastrar musica");
        System.out.println("2.  Listar musicas");
        System.out.println("3.  Buscar por titulo");
        System.out.println("4.  Buscar por artista");
        System.out.println("5.  Buscar por genero");
        System.out.println("-- MINHA CONTA --");
        System.out.println("6.  Reproduzir musica (Alta Qualidade)");
        System.out.println("7.  Ver historico");
        System.out.println("8.  Criar playlist (ilimitado)");
        System.out.println("9.  Ver playlists");
        System.out.println("10. Adicionar musica a playlist");
        System.out.println("11. Remover musica da playlist");
        System.out.println("12. Reproduzir playlist");
        System.out.println("13. Meus detalhes");
        System.out.println("14. Baixar musica");
        System.out.println("15. Ver musicas baixadas");
        System.out.println("-- PLAYLISTS AUTOMATICAS --");
        System.out.println("16. Gerar playlist automatica");
        System.out.println("0.  Voltar");
    }

    public static void processarMenuConta(int opcao) {
        boolean isPremium = usuarioLogado instanceof UsuarioPremium;
        switch (opcao) {
            case 1:  cadastrarMusica();                     break;
            case 2:  listarMusicas();                       break;
            case 3:  buscarPorTitulo();                     break;
            case 4:  buscarPorArtista();                    break;
            case 5:  buscarPorGenero();                     break;
            case 6:  reproduzirMusica();                    break;
            case 7:  usuarioLogado.exibirHistorico();       break;
            case 8:  criarPlaylist();                       break;
            case 9:  usuarioLogado.listarPlaylists();       break;
            case 10: adicionarMusicaPlaylist();             break;
            case 11: removerMusicaPlaylist();               break;
            case 12: reproduzirPlaylist();                  break;
            case 13: usuarioLogado.exibirDetalhes();        break;
            case 14:
                if (isPremium) baixarMusica();
                else ((UsuarioFree) usuarioLogado).exibirUpgrade();
                break;
            case 15:
                if (isPremium) ((UsuarioPremium) usuarioLogado).listarMusicasBaixadas();
                else gerarPlaylistAutomatica();
                break;
            case 16:
                if (isPremium) gerarPlaylistAutomatica();
                else System.out.println("Opcao invalida!");
                break;
            case 0: break;
            default: System.out.println("Opcao invalida!");
        }
    }

    // =========================================================
    // Acoes da conta
    // =========================================================

    public static void reproduzirMusica() {
        listarMusicas();
        if (catalogo.isEmpty()) return;
        System.out.print("Escolha o numero da musica: ");
        int num = lerOpcao();
        if (num < 1 || num > catalogo.size()) {
            System.out.println("Indice invalido!"); return;
        }
        usuarioLogado.reproduzirMusica(catalogo.get(num - 1));
    }

    public static void criarPlaylist() {
        System.out.print("\nNome da nova playlist: ");
        String nome = scanner.nextLine();
        try {
            usuarioLogado.criarPlaylist(nome);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public static void reproduzirPlaylist() {
        usuarioLogado.listarPlaylists();
        if (usuarioLogado.getTotalPlaylists() == 0) return;
        System.out.print("Numero da playlist: ");
        Playlist p = usuarioLogado.getPlaylist(lerOpcao());
        if (p == null) return;
        // Polimorfismo: chama a versao correta de reproduzir()
        // (Playlist ou PlaylistAutomatica — contrato da interface Reproduzivel)
        p.reproduzir();
    }

    public static void baixarMusica() {
        listarMusicas();
        if (catalogo.isEmpty()) return;
        System.out.print("Numero da musica para baixar: ");
        int num = lerOpcao();
        if (num < 1 || num > catalogo.size()) {
            System.out.println("Indice invalido!"); return;
        }
        // Downcasting para UsuarioPremium — ja verificado com instanceof no chamador
        // Chama baixar() da interface Baixavel
        ((UsuarioPremium) usuarioLogado).baixar(catalogo.get(num - 1));
    }

    public static void gerarPlaylistAutomatica() {
        System.out.println("\n--- PLAYLISTS AUTOMATICAS ---");
        System.out.println("1. Top 10 Mais Tocadas");
        System.out.println("2. Recomendadas para Voce");
        System.out.println("3. Adicionadas Recentemente");
        System.out.print("Escolha: ");
        int opcao = lerOpcao();

        String criterio;
        switch (opcao) {
            case 2: criterio = "recomendadas"; break;
            case 3: criterio = "recentes";     break;
            default: criterio = "top";         break;
        }

        // Usa o servico GeradorRecomendacoes para criar a PlaylistAutomatica
        PlaylistAutomatica pa = GeradorRecomendacoes.gerar(criterio, catalogo);
        usuarioLogado.getPlaylists().add(pa);
        System.out.println("Playlist automatica adicionada com sucesso!");
    }

    // =========================================================
    // Estatisticas
    // =========================================================

    public static void exibirEstatisticas() {
        System.out.println("\n--- ESTATISTICAS DO SISTEMA ---");

        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuario cadastrado ainda.");
            return;
        }

        int totalFree = 0, totalPremium = 0;
        int repFree = 0, repPremium = 0;
        int totalAnuncios = 0, totalBaixadas = 0;

        for (Usuario u : usuarios) {
            if (u instanceof UsuarioPremium) {
                totalPremium++;
                repPremium += u.getTotalReproducoes();
                totalBaixadas += ((UsuarioPremium) u).getTotalBaixadas();
            } else if (u instanceof UsuarioFree) {
                totalFree++;
                repFree += u.getTotalReproducoes();
                totalAnuncios += ((UsuarioFree) u).getTotalAnuncios();
            }
        }

        int totalRep = repFree + repPremium;

        System.out.println("Total de usuarios: " + usuarios.size());
        System.out.println("  Free:    " + totalFree + " usuario(s)");
        System.out.println("  Premium: " + totalPremium + " usuario(s)");
        System.out.println("\nReproducoes totais: " + totalRep);

        if (totalRep > 0) {
            System.out.printf("  Free:    %d reproducoes (%d%%)%n",
                repFree, (repFree * 100) / totalRep);
            System.out.printf("  Premium: %d reproducoes (%d%%)%n",
                repPremium, (repPremium * 100) / totalRep);
        } else {
            System.out.println("  Free:    " + repFree);
            System.out.println("  Premium: " + repPremium);
        }

        System.out.println("\nAnuncios exibidos (Free): " + totalAnuncios);
        System.out.println("Musicas baixadas (Premium): " + totalBaixadas);
        System.out.println("Musicas no catalogo: " + catalogo.size());

        // Usa o servico de recomendacoes para exibir distribuicao de generos
        GeradorRecomendacoes.exibirDistribuicaoGeneros(catalogo);
    }

    // =========================================================
    // Operacoes do catalogo
    // =========================================================

    public static void cadastrarMusica() {
        System.out.println("\n--- CADASTRAR MUSICA ---");
        System.out.print("Titulo: ");
        String titulo = scanner.nextLine();
        System.out.print("Artista: ");
        String artista = scanner.nextLine();
        System.out.print("Duracao (segundos, 1-3599): ");
        int duracao = lerOpcao();
        System.out.println("Generos: Pop, Rock, Jazz, Eletrônica, Hip-Hop, Clássica");
        System.out.print("Genero: ");
        String genero = scanner.nextLine();
        try {
            catalogo.add(new Musica(titulo, artista, duracao, genero));
            System.out.println("Musica cadastrada com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        }
    }

    public static void listarMusicas() {
        System.out.println("\n--- MUSICAS CADASTRADAS ---");
        if (catalogo.isEmpty()) { System.out.println("Nenhuma musica cadastrada."); return; }
        for (int i = 0; i < catalogo.size(); i++) {
            catalogo.get(i).exibir(i + 1);
        }
    }

    public static void buscarPorTitulo() {
        System.out.print("\nDigite o titulo: ");
        String busca = scanner.nextLine().trim();
        boolean achou = false;
        for (Musica m : catalogo) {
            if (m.contemTitulo(busca)) {
                System.out.println("Encontrado: " + m.getTitulo() + " - " + m.getArtista());
                achou = true;
            }
        }
        if (!achou) System.out.println("Nada encontrado.");
    }

    public static void buscarPorArtista() {
        System.out.print("\nDigite o artista: ");
        String busca = scanner.nextLine().trim();
        boolean achou = false;
        for (Musica m : catalogo) {
            if (m.contemArtista(busca)) {
                System.out.println("Encontrado: " + m.getTitulo() + " [" + m.getArtista() + "]");
                achou = true;
            }
        }
        if (!achou) System.out.println("Artista nao encontrado.");
    }

    public static void buscarPorGenero() {
        System.out.print("\nDigite o genero: ");
        String busca = scanner.nextLine().trim();
        boolean achou = false;
        for (Musica m : catalogo) {
            if (m.getGenero().equalsIgnoreCase(busca)) {
                System.out.println("Encontrado: " + m.getTitulo() + " (" + m.getGenero() + ")");
                achou = true;
            }
        }
        if (!achou) System.out.println("Nenhuma musica nesse genero.");
    }

    public static void adicionarMusicaPlaylist() {
        usuarioLogado.listarPlaylists();
        if (usuarioLogado.getTotalPlaylists() == 0) return;
        System.out.print("Numero da playlist: ");
        Playlist playlist = usuarioLogado.getPlaylist(lerOpcao());
        if (playlist == null) return;
        listarMusicas();
        if (catalogo.isEmpty()) return;
        System.out.print("Numero da musica: ");
        int num = lerOpcao();
        if (num < 1 || num > catalogo.size()) { System.out.println("Invalido!"); return; }
        try {
            playlist.adicionarMusica(catalogo.get(num - 1));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public static void removerMusicaPlaylist() {
        usuarioLogado.listarPlaylists();
        if (usuarioLogado.getTotalPlaylists() == 0) return;
        System.out.print("Numero da playlist: ");
        Playlist playlist = usuarioLogado.getPlaylist(lerOpcao());
        if (playlist == null) return;
        playlist.listarMusicas();
        if (playlist.getTotalMusicas() == 0) return;
        System.out.print("Numero da musica para remover: ");
        playlist.removerMusica(lerOpcao());
    }

    // =========================================================
    // Utilitarios
    // =========================================================

    public static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void adicionarMusicasTeste() {
        try {
            catalogo.add(new Musica("Bohemian Rhapsody", "Queen", 354, "Rock"));
            catalogo.add(new Musica("Billie Jean", "Michael Jackson", 293, "Pop"));
            catalogo.add(new Musica("Smells Like Teen Spirit", "Nirvana", 301, "Rock"));
            catalogo.add(new Musica("So What", "Miles Davis", 545, "Jazz"));
            catalogo.add(new Musica("Lose Yourself", "Eminem", 326, "Hip-Hop"));
            catalogo.add(new Musica("Around the World", "Daft Punk", 428, "Eletrônica"));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro nos dados de teste: " + e.getMessage());
        }
    }
}