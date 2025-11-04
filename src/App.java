import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Playlist playlist = new Playlist("Favoritas do Thurzin");
        Player player = new Player(playlist);

        int opcao;

        do {
            System.out.println("\n=== GERENCIADOR DE PLAYLIST ===");
            System.out.println("1. Adicionar musica");
            System.out.println("2. Remover musica");
            System.out.println("3. Listar musicas");
            System.out.println("4. Buscar por artista");
            System.out.println("5. Tocar");
            System.out.println("6. Pausar");
            System.out.println("7. Proxima musica");
            System.out.println("8. Musica anterior");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = sc.nextInt();
            sc.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.print("Titulo: ");
                    String titulo = sc.nextLine();
                    System.out.print("Artista: ");
                    String artista = sc.nextLine();
                    System.out.print("Duracao (em minutos): ");
                    double duracao = sc.nextDouble();
                    sc.nextLine();
                    Musica nova = new Musica(titulo, artista, duracao);
                    playlist.adicionarMusica(nova);
                    break;

                case 2:
                    System.out.print("Titulo da musica para remover: ");
                    String remover = sc.nextLine();
                    playlist.removerMusica(remover);
                    break;

                case 3:
                    playlist.listarMusicas();
                    break;

                case 4:
                    System.out.print("Nome do artista: ");
                    String busca = sc.nextLine();
                    Musica encontrada = playlist.buscarPorArtista(busca);
                    if (encontrada != null) {
                        System.out.println("Musica encontrada: " + encontrada);
                    } else {
                        System.out.println("Nenhuma musica encontrada para esse artista.");
                    }
                    break;

                case 5:
                    player.tocar();
                    break;

                case 6:
                    player.pausar();
                    break;

                case 7:
                    player.proxima();
                    break;

                case 8:
                    player.anterior();
                    break;

                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }
        } while (opcao != 0);

        sc.close();
    }
}