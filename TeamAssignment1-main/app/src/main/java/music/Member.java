package music;

// Member (Pengguna Playlist) merupakan child class dari User
public class Member extends User {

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
    public Lagu cariLagu(Playlist playlist, String judul) {
        System.out.println("\nMember " + getName()
                + " mencari lagu \"" + judul + "\".");
        return playlist.cariLagu(judul);
    }

    // Member melihat detail lagu tertentu berdasarkan nomor urut
    public void lihatDetailLagu(Playlist playlist, int nomor) {
        playlist.tampilkanDetail(nomor);
    }

    // Member menghitung rata-rata durasi lagu di playlist
    public double hitungRataRataDurasi(Playlist playlist) {
        double rataRata = playlist.hitungRataRataDurasi();
        System.out.printf("%nRata-rata durasi %d lagu: %.2f menit%n",
                playlist.getJumlahLagu(), rataRata);
        return rataRata;
    }
}
