public class Player {
    private Playlist playlist;
    private int musicaAtual;
    private boolean tocando;

    public Player(Playlist playlist) {
        this.playlist = playlist;
        this.musicaAtual = 0;
        this.tocando = false;
    }

    public void tocar() {
        if (playlist.getMusicas().isEmpty()) {
            System.out.println("A playlist esta vazia!");
            return;
        }
        tocando = true;
        System.out.println("Tocando agora: " + playlist.getMusicas().get(musicaAtual));
    }

    public void pausar() {
        if (tocando) {
            tocando = false;
            System.out.println("Musica pausada.");
        } else {
            System.out.println("Nenhuma musica esta tocando.");
        }
    }

    public void proxima() {
        if (playlist.getMusicas().isEmpty()) {
            System.out.println("A playlist esta vazia!");
            return;
        }
        musicaAtual = (musicaAtual + 1) % playlist.getMusicas().size();
        System.out.println("Proxima musica: " + playlist.getMusicas().get(musicaAtual));
    }

    public void anterior() {
        if (playlist.getMusicas().isEmpty()) {
            System.out.println("A playlist esta vazia!");
            return;
        }
        musicaAtual = (musicaAtual - 1 + playlist.getMusicas().size()) % playlist.getMusicas().size();
        System.out.println("Musica anterior: " + playlist.getMusicas().get(musicaAtual));
    }
}
