import java.util.ArrayList;

public class Playlist {
    private String nome;
    private ArrayList<Musica> musicas;

    public Playlist(String nome) {
        this.nome = nome;
        this.musicas = new ArrayList<>();
    }

    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
        System.out.println("Musica adicionada: " + musica.getTitulo());
    }

    public void removerMusica(String titulo) {
        boolean removida = false;
        for (Musica m : musicas) {
            if (m.getTitulo().equalsIgnoreCase(titulo)) {
                musicas.remove(m);
                System.out.println("Musica removida: " + titulo);
                removida = true;
                break;
            }
        }
        if (!removida) {
            System.out.println("Musica nao encontrada: " + titulo);
        }
    }

    public void listarMusicas() {
        if (musicas.isEmpty()) {
            System.out.println("Nenhuma musica na playlist.");
        } else {
            System.out.println("Playlist: " + nome);
            for (int i = 0; i < musicas.size(); i++) {
                System.out.println((i + 1) + ". " + musicas.get(i));
            }
        }
    }

    public Musica buscarPorArtista(String artista) {
        for (Musica m : musicas) {
            if (m.getArtista().equalsIgnoreCase(artista)) {
                return m;
            }
        }
        return null;
    }

    public ArrayList<Musica> getMusicas() {
        return musicas;
    }

    public String getNome() {
        return nome;
    }
}
