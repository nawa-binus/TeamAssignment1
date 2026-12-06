/*
 * ============================================================
 *  Tugas Kelompok 1 - Data Structures and Algorithm Analysis
 *  Sistem Manajemen Playlist Musik (OOP + Array)
 *
 *  Anggota Kelompok:
 *   1. Agnesti Shiffa Pertiwi            - 2902868296
 *   2. Anisha Maharani Kusumadewi Rondi  - 2902853924
 *   3. Faisal Farhansyah                 - 2602297112
 *   4. I Made Nawa Aripurna              - 2902867431
 *   5. Muksalmina                        - 2902868232
 * ============================================================
 */

// File tunggal untuk dikumpulkan ke LMS. Jalankan: java PlaylistOOP.java
// Program utama: menjalankan skenario demo Admin dan Member
public class PlaylistOOP {

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("    SISTEM MANAJEMEN PLAYLIST MUSIK (OOP)");
        System.out.println("==============================================");

        // Array Song[] di dalam Playlist menyimpan kumpulan objek lagu (kapasitas 5)
        Playlist playlist = new Playlist(5);

        Admin admin = new Admin("Nawa");
        Member member = new Member("Agnes");

        // Polymorphism: Admin dan Member disimpan dalam array bertipe User.
        // Pemanggilan u.tampilkanAkses() menjalankan versi milik objek aslinya.
        System.out.println("\n--- 1. Hak akses (polymorphism) ---");
        User[] users = { admin, member };
        for (User u : users) {
            u.tampilkanAkses();
        }

        // Admin menambahkan lagu. Lagu ke-6 ditolak karena array sudah penuh.
        System.out.println("\n--- 2. Admin menambahkan lagu ---");
        admin.tambahLagu(playlist, new Song("Bohemian Rhapsody", "Queen", 5.92));
        admin.tambahLagu(playlist, new Song("Hotel California", "Eagles", 6.50));
        admin.tambahLagu(playlist, new Song("Imagine", "John Lennon", 3.05));
        admin.tambahLagu(playlist, new Song("Shape of You", "Ed Sheeran", 3.90));
        admin.tambahLagu(playlist, new Song("Laskar Pelangi", "Nidji", 4.33));
        admin.tambahLagu(playlist, new Song("Yellow", "Coldplay", 4.45));

        // Admin melihat daftar lagu yang tersimpan
        System.out.println("\n--- 3. Admin melihat daftar lagu ---");
        admin.lihatPlaylist(playlist);

        // Member menelusuri lagu
        System.out.println("\n--- 4. Member melihat daftar lagu ---");
        member.lihatPlaylist(playlist);

        // Member mencari lagu berdasarkan judul (linear search)
        System.out.println("\n--- 5. Member mencari lagu ---");
        member.cariLagu(playlist, "imagine");
        member.cariLagu(playlist, "Yellow");

        // Member melihat detail lagu tertentu
        System.out.println("\n--- 6. Member melihat detail lagu ---");
        member.lihatDetailLagu(playlist, 2);

        // Member menghitung rata-rata durasi lagu
        System.out.println("\n--- 7. Member menghitung rata-rata durasi ---");
        member.hitungRataRataDurasi(playlist);

        System.out.println("\n==============================================");
        System.out.println("               Program selesai");
        System.out.println("==============================================");
    }
}

// Class Song (Lagu) merepresentasikan satu lagu.
// Enkapsulasi: semua atribut private dan hanya diakses lewat getter/setter.
class Song {
    private String title;     // judul
    private String artist;    // artis
    private double duration;  // durasi dalam menit, contoh 3.5 = 3 menit 30 detik

    // Constructor untuk membuat objek lagu dengan judul, artis, dan durasi
    public Song(String title, String artist, double duration) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
    }

    // Getter: mengembalikan nilai atribut tanpa membuka akses langsung ke atribut
    public String getTitle() {
        return this.title;
    }

    public String getArtist() {
        return this.artist;
    }

    public double getDuration() {
        return this.duration;
    }

    // Setter: mengubah nilai atribut lewat method, bukan lewat akses langsung
    public void setTitle(String title) {
        this.title = title;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    // Menampilkan informasi lengkap lagu: judul, artis, dan durasi
    public void tampilkanInfo() {
        System.out.println("Judul  : " + title);
        System.out.println("Artis  : " + artist);
        System.out.printf("Durasi : %.2f menit%n", duration);
    }
}

// Parent class untuk Admin dan Member
class User {

    private String name;

    // Constructor untuk mengisi nama pengguna
    public User(String name) {
        this.name = name;
    }

    // Getter untuk mengambil nama pengguna
    public String getName() {
        return name;
    }

    // Method akses umum yang akan di-override
    public void tampilkanAkses() {
        System.out.println("Akses pengguna umum.");
    }
}

// Admin merupakan child class dari User
class Admin extends User {

    // Constructor Admin
    public Admin(String name) {
        super(name);
    }

    // Polymorphism: mengubah implementasi method parent
    @Override
    public void tampilkanAkses() {
        System.out.println("Admin " + getName()
                + " memiliki akses menambahkan dan melihat lagu.");
    }

    // Admin menambahkan lagu ke playlist (disimpan ke array di class Playlist)
    public void tambahLagu(Playlist playlist, Song song) {
        System.out.print("Admin " + getName() + ": ");
        playlist.tambahLagu(song);
    }

    // Admin dapat melihat daftar lagu
    public void lihatPlaylist(Playlist playlist) {
        playlist.tampilkanLagu();
    }
}

// Member (Pengguna Playlist) merupakan child class dari User
class Member extends User {

    // Constructor Member: nama diteruskan ke constructor User
    public Member(String name) {
        super(name);
    }

    // Polymorphism: implementasi khusus untuk Member
    @Override
    public void tampilkanAkses() {
        System.out.println("Member " + getName()
                + " memiliki akses melihat, mencari, melihat detail, dan menghitung rata-rata durasi lagu.");
    }

    // Member melihat seluruh daftar lagu
    public void lihatPlaylist(Playlist playlist) {
        playlist.tampilkanLagu();
    }

    // Member mencari lagu berdasarkan judul
    public Song cariLagu(Playlist playlist, String title) {
        System.out.println("\nMember " + getName()
                + " mencari lagu \"" + title + "\".");
        return playlist.cariLagu(title);
    }

    // Member melihat detail lagu tertentu berdasarkan nomor urut
    public void lihatDetailLagu(Playlist playlist, int nomor) {
        playlist.tampilkanDetail(nomor);
    }

    // Member menghitung rata-rata durasi lagu di playlist
    public double hitungRataRataDurasi(Playlist playlist) {
        double rataRata = playlist.hitungRataRataDurasi();
        System.out.printf("%nRata-rata durasi %d lagu: %.2f menit%n",
                playlist.getSongCount(), rataRata);
        return rataRata;
    }
}

// Class untuk mengelola kumpulan lagu.
// Struktur data: array Song[] berkapasitas tetap, ditambah penghitung songCount
// yang menunjukkan berapa slot array yang sudah terisi.
class Playlist {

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
