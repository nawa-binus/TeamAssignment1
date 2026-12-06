package music;

// Class Lagu merepresentasikan satu lagu.
// Enkapsulasi: semua atribut private dan hanya diakses lewat getter/setter.
public class Lagu {
    private String judul;
    private String artis;
    private double durasi;    // dalam menit, contoh 3.5 = 3 menit 30 detik

    // Constructor untuk membuat objek lagu dengan judul, artis, dan durasi
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // Getter: mengembalikan nilai atribut tanpa membuka akses langsung ke atribut
    public String getJudul() {
        return this.judul;
    }

    public String getArtis() {
        return this.artis;
    }

    public double getDurasi() {
        return this.durasi;
    }

    // Setter: mengubah nilai atribut lewat method, bukan lewat akses langsung
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setArtis(String artis) {
        this.artis = artis;
    }

    public void setDurasi(double durasi) {
        this.durasi = durasi;
    }

    // Menampilkan informasi lengkap lagu: judul, artis, dan durasi
    public void tampilkanInfo() {
        System.out.println("Judul  : " + judul);
        System.out.println("Artis  : " + artis);
        System.out.printf("Durasi : %.2f menit%n", durasi);
    }
}
