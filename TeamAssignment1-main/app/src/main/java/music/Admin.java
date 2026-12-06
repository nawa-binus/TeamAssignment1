
package music;

// Admin merupakan child class dari User
public class Admin extends User {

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

    // Admin menambahkan lagu ke playlist
    public void tambahLagu(Playlist playlist, Song song) {

        System.out.println("\nAdmin " + getName()
                + " sedang menambahkan lagu.");

        playlist.tambahLagu(song);
    }

    // Admin dapat melihat daftar lagu
    public void lihatPlaylist(Playlist playlist) {
        playlist.tampilkanLagu();
    }
}