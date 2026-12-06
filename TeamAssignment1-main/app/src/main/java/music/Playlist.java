
package music;

// Class untuk mengelola kumpulan lagu
public class Playlist {

    private Song[] songs;
    private int songCount;

    // Constructor untuk menentukan kapasitas playlist
    public Playlist(int capacity) {
        songs = new Song[capacity];
        songCount = 0;
    }

    // Menambahkan lagu ke dalam array
    public void tambahLagu(Song song) {

        if (songCount < songs.length) {
            songs[songCount] = song;
            songCount++;

            System.out.println("Lagu berhasil ditambahkan!");
        } else {
            System.out.println("Playlist sudah penuh!");
        }
    }

    // Menampilkan semua lagu dalam playlist
    public void tampilkanLagu() {

        System.out.println("\n=== DAFTAR PLAYLIST ===");

        if (songCount == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }

        for (int i = 0; i < songCount; i++) {
            System.out.println("\nLagu ke-" + (i + 1));
            System.out.println("Judul  : " + songs[i].getTitle());
            System.out.println("Artis  : " + songs[i].getArtist());
            System.out.println("Durasi : " + songs[i].getDuration()
                    + " detik");
        }
    }

    // Mencari lagu berdasarkan judul menggunakan Linear Search
    public void cariLagu(String title) {

        boolean ditemukan = false;

        for (int i = 0; i < songCount; i++) {

            if (songs[i].getTitle().equalsIgnoreCase(title)) {

                System.out.println("\n=== LAGU DITEMUKAN ===");
                System.out.println("Judul  : " + songs[i].getTitle());
                System.out.println("Artis  : " + songs[i].getArtist());
                System.out.println("Durasi : " + songs[i].getDuration()
                        + " detik");

                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Lagu tidak ditemukan.");
        }
    }
}