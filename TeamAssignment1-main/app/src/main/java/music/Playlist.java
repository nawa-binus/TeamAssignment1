package music;

// Class untuk mengelola kumpulan lagu.
// Struktur data: array Lagu[] berkapasitas tetap, ditambah penghitung jumlahLagu
// yang menunjukkan berapa slot array yang sudah terisi.
public class Playlist {

    private Lagu[] daftarLagu;
    private int jumlahLagu;

    // Constructor: membuat array kosong sesuai kapasitas playlist
    public Playlist(int capacity) {
        daftarLagu = new Lagu[capacity];
        jumlahLagu = 0;
    }

    // Mengembalikan jumlah lagu yang sudah tersimpan
    public int getJumlahLagu() {
        return jumlahLagu;
    }

    // Menambahkan lagu ke slot kosong berikutnya di array.
    // Jika array sudah penuh, lagu ditolak. Kompleksitas O(1).
    public boolean tambahLagu(Lagu lagu) {
        if (jumlahLagu < daftarLagu.length) {
            daftarLagu[jumlahLagu] = lagu;
            jumlahLagu++;
            System.out.println("Lagu \"" + lagu.getJudul() + "\" berhasil ditambahkan!");
            return true;
        }
        System.out.println("Playlist sudah penuh! Lagu \"" + lagu.getJudul() + "\" tidak ditambahkan.");
        return false;
    }

    // Menampilkan semua lagu dengan menelusuri array dari indeks 0
    // sampai jumlahLagu - 1. Kompleksitas O(n).
    public void tampilkanLagu() {
        System.out.println("\n=== DAFTAR PLAYLIST (" + jumlahLagu + "/" + daftarLagu.length + " lagu) ===");

        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }

        for (int i = 0; i < jumlahLagu; i++) {
            System.out.printf("%d. %-20s %-14s %5.2f menit%n", i + 1,
                    daftarLagu[i].getJudul(), daftarLagu[i].getArtis(), daftarLagu[i].getDurasi());
        }
    }

    // Menampilkan detail satu lagu berdasarkan nomor urut (mulai dari 1).
    // Akses array lewat indeks langsung, kompleksitas O(1).
    public void tampilkanDetail(int nomor) {
        if (nomor < 1 || nomor > jumlahLagu) {
            System.out.println("Lagu nomor " + nomor + " tidak ada di playlist.");
            return;
        }
        System.out.println("\n=== DETAIL LAGU KE-" + nomor + " ===");
        daftarLagu[nomor - 1].tampilkanInfo();
    }

    // Mencari lagu berdasarkan judul menggunakan Linear Search:
    // bandingkan judul satu per satu dari awal array, berhenti saat ketemu.
    // Kompleksitas O(n).
    public Lagu cariLagu(String judul) {
        for (int i = 0; i < jumlahLagu; i++) {
            if (daftarLagu[i].getJudul().equalsIgnoreCase(judul)) {
                System.out.println("\n=== LAGU DITEMUKAN (posisi ke-" + (i + 1) + ") ===");
                daftarLagu[i].tampilkanInfo();
                return daftarLagu[i];
            }
        }
        System.out.println("Lagu \"" + judul + "\" tidak ditemukan.");
        return null;
    }

    // Menghitung rata-rata durasi: jumlahkan durasi semua lagu,
    // lalu bagi dengan jumlah lagu. Kompleksitas O(n).
    public double hitungRataRataDurasi() {
        if (jumlahLagu == 0) {
            return 0;
        }
        double total = 0;
        for (int i = 0; i < jumlahLagu; i++) {
            total += daftarLagu[i].getDurasi();
        }
        return total / jumlahLagu;
    }
}
