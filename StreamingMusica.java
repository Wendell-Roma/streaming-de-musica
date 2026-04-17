import java.util.ArrayList;
import java.util.Scanner;

// Entrega CP4

public class StreamingMusica {

    static ArrayList<Musica> catalogo = new ArrayList<>();
    static final String[] GENEROS_VALIDOS = {"Pop", "Rock", "Jazz", "Eletrônica", "Hip-Hop", "Clássica"};
    static Scanner scanner = new Scanner(System.in);

    // Usuário ativo — pode ser Free ou Premium (declarado como Usuario base)
    static Usuario usuarioAtivo = null;

    public static void main(String[] args) {
        adicionarMusicasTeste();
        cadastrarUsuario();      // define o tipo de conta na entrada

        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);

        System.out.println("\nObrigado por usar o Sistema de Streaming! Até logo!");
        scanner.close();
    }

    // =========================================================
    // Cadastro de usuário na entrada
    // =========================================================

    /** Solicita nome, email e tipo de conta para criar o usuário ativo */
    public static void cadastrarUsuario() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("      BEM-VINDO AO STREAMING DE MÚSICA ");
        System.out.println("=".repeat(50));

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite seu email: ");
        String email = scanner.nextLine();

        System.out.println("\nEscolha o tipo de conta:");
        System.out.println("1. Free (Gratuito)");
        System.out.println("2. Premium (Pago)");
        System.out.print("Escolha: ");
        int tipoConta = lerOpcao();

        try {
            if (tipoConta == 2) {
                // Escolha do plano Premium
                System.out.println("\nEscolha o plano Premium:");
                System.out.println("1. Mensal  (R$ 19,90/mês)");
                System.out.println("2. Anual   (R$ 199,00/ano)");
                System.out.println("3. Familiar (R$ 29,90/mês)");
                System.out.print("Escolha: ");
                int opcaoPlano = lerOpcao();

                String plano;
                switch (opcaoPlano) {
                    case 2:  plano = "Anual";    break;
                    case 3:  plano = "Familiar"; break;
                    default: plano = "Mensal";   break;
                }

                usuarioAtivo = new UsuarioPremium(nome, email, plano);
                System.out.println("\nConta Premium (" + plano + ") criada com sucesso!");

            } else {
                usuarioAtivo = new UsuarioFree(nome, email);
                System.out.println("\nConta Free criada com sucesso!");
                System.out.println("Dica: você pode criar até 3 playlists e ouve anúncios a cada 3 músicas.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar conta: " + e.getMessage());
            System.out.println("Criando conta Free padrão...");
            usuarioAtivo = new UsuarioFree("Usuário", "usuario@email.com");
        }
    }

    // =========================================================
    // Menus adaptados ao tipo de usuário
    // =========================================================

    public static void exibirMenu() {
        System.out.println("\n" + "=".repeat(50));

        // Identifica o tipo e exibe menu correspondente
        if (usuarioAtivo instanceof UsuarioPremium) {
            exibirMenuPremium();
        } else {
            exibirMenuFree();
        }

        System.out.println("=".repeat(50));
        System.out.print("Escolha uma opção: ");
    }

    private static void exibirMenuFree() {
        UsuarioFree free = (UsuarioFree) usuarioAtivo;
        System.out.println("MENU FREE — Olá, " + free.getNome() + "!");
        System.out.println("-- CATÁLOGO --");
        System.out.println("1.  Cadastrar música no catálogo");
        System.out.println("2.  Listar músicas do catálogo");
        System.out.println("3.  Buscar por título");
        System.out.println("4.  Buscar por artista");
        System.out.println("5.  Buscar por gênero");
        System.out.println("-- MINHA CONTA --");
        System.out.println("6.  Reproduzir música");
        System.out.println("7.  Ver histórico");
        System.out.println("8.  Criar playlist (máx. " + free.getLimitePlaylists() + ")");
        System.out.println("9.  Ver playlists");
        System.out.println("10. Adicionar música à playlist");
        System.out.println("11. Remover música da playlist");
        System.out.println("12. Ver planos Premium");
        System.out.println("0.  Sair");
    }

    private static void exibirMenuPremium() {
        UsuarioPremium premium = (UsuarioPremium) usuarioAtivo;
        System.out.println("MENU PREMIUM (" + premium.getPlano() + ") — Olá, " + premium.getNome() + "!");
        System.out.println("-- CATÁLOGO --");
        System.out.println("1.  Cadastrar música no catálogo");
        System.out.println("2.  Listar músicas do catálogo");
        System.out.println("3.  Buscar por título");
        System.out.println("4.  Buscar por artista");
        System.out.println("5.  Buscar por gênero");
        System.out.println("-- MINHA CONTA --");
        System.out.println("6.  Reproduzir música (Alta Qualidade)");
        System.out.println("7.  Ver histórico");
        System.out.println("8.  Criar playlist (ilimitado)");
        System.out.println("9.  Ver playlists");
        System.out.println("10. Adicionar música à playlist");
        System.out.println("11. Remover música da playlist");
        System.out.println("12. Baixar música");
        System.out.println("13. Ver músicas baixadas");
        System.out.println("0.  Sair");
    }

    public static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void processarOpcao(int opcao) {
        // Opções 1–5 e 7–11 são comuns; 6, 8, 12, 13 têm comportamento diferente por tipo
        switch (opcao) {
            case 1:  cadastrarMusica();          break;
            case 2:  listarMusicas();             break;
            case 3:  buscarPorTitulo();           break;
            case 4:  buscarPorArtista();          break;
            case 5:  buscarPorGenero();           break;
            case 6:  reproduzirMusica();          break;
            case 7:  usuarioAtivo.exibirHistorico(); break;
            case 8:  criarPlaylist();             break;
            case 9:  usuarioAtivo.listarPlaylists(); break;
            case 10: adicionarMusicaPlaylist();   break;
            case 11: removerMusicaPlaylist();     break;
            case 12: opcao12();                   break;
            case 13: opcao13();                   break;
            case 0:                               break;
            default: System.out.println("Opção inválida!");
        }
    }

    // =========================================================
    // Ações específicas por tipo de usuário
    // =========================================================

    /** Opção 12: upgrade info (Free) ou baixar música (Premium) */
    private static void opcao12() {
        if (usuarioAtivo instanceof UsuarioPremium) {
            baixarMusica();
        } else {
            ((UsuarioFree) usuarioAtivo).exibirUpgrade();
        }
    }

    /** Opção 13: apenas Premium — listar músicas baixadas */
    private static void opcao13() {
        if (usuarioAtivo instanceof UsuarioPremium) {
            ((UsuarioPremium) usuarioAtivo).listarMusicasBaixadas();
        } else {
            System.out.println("Opção inválida!");
        }
    }

    /** Reproduz uma música do catálogo usando o método sobrescrito do usuário ativo */
    public static void reproduzirMusica() {
        listarMusicas();
        if (catalogo.isEmpty()) return;

        System.out.print("Escolha o número da música: ");
        int num = lerOpcao();

        if (num < 1 || num > catalogo.size()) {
            System.out.println("Índice inválido!");
            return;
        }
        // Chama reproduzirMusica() — comportamento varia conforme o tipo (Free ou Premium)
        usuarioAtivo.reproduzirMusica(catalogo.get(num - 1));
    }

    /** Baixar música — exclusivo Premium */
    public static void baixarMusica() {
        listarMusicas();
        if (catalogo.isEmpty()) return;

        System.out.print("Escolha o número da música para baixar: ");
        int num = lerOpcao();

        if (num < 1 || num > catalogo.size()) {
            System.out.println("Índice inválido!");
            return;
        }
        ((UsuarioPremium) usuarioAtivo).baixarMusica(catalogo.get(num - 1));
    }

    /** Cria playlist usando o método sobrescrito (Free respeita limite, Premium não) */
    public static void criarPlaylist() {
        System.out.print("\nNome da nova playlist: ");
        String nome = scanner.nextLine();
        try {
            usuarioAtivo.criarPlaylist(nome);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // =========================================================
    // Operações do catálogo (iguais ao CP3)
    // =========================================================

    public static void cadastrarMusica() {
        System.out.println("\n--- CADASTRAR MÚSICA ---");
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Artista: ");
        String artista = scanner.nextLine();
        System.out.print("Duração (segundos, 1–3599): ");
        int duracao = lerOpcao();
        System.out.println("Gêneros: Pop, Rock, Jazz, Eletrônica, Hip-Hop, Clássica");
        System.out.print("Gênero: ");
        String genero = scanner.nextLine();

        try {
            catalogo.add(new Musica(titulo, artista, duracao, genero));
            System.out.println("Música cadastrada com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        }
    }

    public static void listarMusicas() {
        System.out.println("\n--- MÚSICAS CADASTRADAS ---");
        if (catalogo.isEmpty()) { System.out.println("Nenhuma música cadastrada."); return; }
        for (int i = 0; i < catalogo.size(); i++) {
            catalogo.get(i).exibir(i + 1);
        }
    }

    public static void buscarPorTitulo() {
        System.out.print("\nDigite o título: ");
        String busca = scanner.nextLine().trim();
        boolean encontrou = false;
        for (Musica m : catalogo) {
            if (m.contemTitulo(busca)) {
                System.out.println("Encontrado: " + m.getTitulo() + " - " + m.getArtista());
                encontrou = true;
            }
        }
        if (!encontrou) System.out.println("Nada encontrado.");
    }

    public static void buscarPorArtista() {
        System.out.print("\nDigite o artista: ");
        String busca = scanner.nextLine().trim();
        boolean encontrou = false;
        for (Musica m : catalogo) {
            if (m.contemArtista(busca)) {
                System.out.println("Encontrado: " + m.getTitulo() + " [" + m.getArtista() + "]");
                encontrou = true;
            }
        }
        if (!encontrou) System.out.println("Artista não encontrado.");
    }

    public static void buscarPorGenero() {
        System.out.print("\nDigite o gênero: ");
        String busca = scanner.nextLine().trim();
        if (!validarGenero(busca)) { System.out.println("Gênero inexistente."); return; }
        boolean encontrou = false;
        for (Musica m : catalogo) {
            if (m.getGenero().equalsIgnoreCase(busca)) {
                System.out.println("Encontrado: " + m.getTitulo() + " (" + m.getGenero() + ")");
                encontrou = true;
            }
        }
        if (!encontrou) System.out.println("Nenhuma música nesse gênero.");
    }

    public static void adicionarMusicaPlaylist() {
        usuarioAtivo.listarPlaylists();
        if (usuarioAtivo.getTotalPlaylists() == 0) return;
        System.out.print("Número da playlist: ");
        Playlist playlist = usuarioAtivo.getPlaylist(lerOpcao());
        if (playlist == null) return;
        listarMusicas();
        if (catalogo.isEmpty()) return;
        System.out.print("Número da música: ");
        int num = lerOpcao();
        if (num < 1 || num > catalogo.size()) { System.out.println("Inválido!"); return; }
        try {
            playlist.adicionarMusica(catalogo.get(num - 1));
        } catch (IllegalArgumentException e) {
            System.out.println("PAAAAAAAAAAAAGAAAAAAAAAAAAAA CARO" + e.getMessage());
        }
    }

    public static void removerMusicaPlaylist() {
        usuarioAtivo.listarPlaylists();
        if (usuarioAtivo.getTotalPlaylists() == 0) return;
        System.out.print("Número da playlist: ");
        Playlist playlist = usuarioAtivo.getPlaylist(lerOpcao());
        if (playlist == null) return;
        playlist.listarMusicas();
        if (playlist.getTotalMusicas() == 0) return;
        System.out.print("Número da música para remover: ");
        playlist.removerMusica(lerOpcao());
    }

    // =========================================================
    // Utilitários
    // =========================================================

    public static boolean validarGenero(String genero) {
        for (String g : GENEROS_VALIDOS) {
            if (g.equalsIgnoreCase(genero)) return true;
        }
        return false;
    }

    public static String formatarDuracao(int segundos) {
        return String.format("%d:%02d", segundos / 60, segundos % 60);
    }

    public static void adicionarMusicasTeste() {
        try {
            catalogo.add(new Musica("Bohemian Rhapsody", "Queen", 354, "Rock"));
            catalogo.add(new Musica("Billie Jean", "Michael Jackson", 293, "Pop"));
            catalogo.add(new Musica("Smells Like Teen Spirit", "Nirvana", 301, "Rock"));
            catalogo.add(new Musica("So What", "Miles Davis", 545, "Jazz"));
            catalogo.add(new Musica("Lose Yourself", "Eminem", 326, "Hip-Hop"));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro nos dados de teste: " + e.getMessage());
        }
    }
}