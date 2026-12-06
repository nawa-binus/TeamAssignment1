package music;

// Class Song (Lagu) merepresentasikan satu lagu.
// Enkapsulasi: semua atribut private dan hanya diakses lewat getter/setter.
public class Song {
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
