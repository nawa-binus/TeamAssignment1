package music;

// Class untuk mengelola kumpulan lagu.
// Struktur data: array Song[] berkapasitas tetap, ditambah penghitung songCount
// yang menunjukkan berapa slot array yang sudah terisi.
public class Playlist {

    private Song[] songs;
    private int songCount;

    // Constructor: membuat array kosong sesuai kapasitas playlist
    public Playlist(int capacity) {
        songs = new Song[capacity];
        songCount = 0;
    }

    // Mengembalikan jumlah lagu yang sudah tersimpan
    public int getSongCount() {
        return songCount;
    }

    // Menambahkan lagu ke slot kosong berikutnya di array.
    // Jika array sudah penuh, lagu ditolak. Kompleksitas O(1).
    public boolean tambahLagu(Song song) {
        if (songCount < songs.length) {
            songs[songCount] = song;
            songCount++;
            System.out.println("Lagu \"" + song.getTitle() + "\" berhasil ditambahkan!");
            return true;
        }
        System.out.println("Playlist sudah penuh! Lagu \"" + song.getTitle() + "\" tidak ditambahkan.");
        return false;
    }

    // Menampilkan semua lagu dengan menelusuri array dari indeks 0
    // sampai songCount - 1. Kompleksitas O(n).
    public void tampilkanLagu() {
        System.out.println("\n=== DAFTAR PLAYLIST (" + songCount + "/" + songs.length + " lagu) ===");

        if (songCount == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }

        for (int i = 0; i < songCount; i++) {
            System.out.printf("%d. %-20s %-14s %5.2f menit%n", i + 1,
                    songs[i].getTitle(), songs[i].getArtist(), songs[i].getDuration());
        }
    }

    // Menampilkan detail satu lagu berdasarkan nomor urut (mulai dari 1).
    // Akses array lewat indeks langsung, kompleksitas O(1).
    public void tampilkanDetail(int nomor) {
        if (nomor < 1 || nomor > songCount) {
            System.out.println("Lagu nomor " + nomor + " tidak ada di playlist.");
            return;
        }
        System.out.println("\n=== DETAIL LAGU KE-" + nomor + " ===");
        songs[nomor - 1].tampilkanInfo();
    }

    // Mencari lagu berdasarkan judul menggunakan Linear Search:
    // bandingkan judul satu per satu dari awal array, berhenti saat ketemu.
    // Kompleksitas O(n).
    public Song cariLagu(String title) {
        for (int i = 0; i < songCount; i++) {
            if (songs[i].getTitle().equalsIgnoreCase(title)) {
                System.out.println("\n=== LAGU DITEMUKAN (posisi ke-" + (i + 1) + ") ===");
                songs[i].tampilkanInfo();
                return songs[i];
            }
        }
        System.out.println("Lagu \"" + title + "\" tidak ditemukan.");
        return null;
    }

    // Menghitung rata-rata durasi: jumlahkan durasi semua lagu,
    // lalu bagi dengan jumlah lagu. Kompleksitas O(n).
    public double hitungRataRataDurasi() {
        if (songCount == 0) {
            return 0;
        }
        double total = 0;
        for (int i = 0; i < songCount; i++) {
            total += songs[i].getDuration();
        }
        return total / songCount;
    }
}
