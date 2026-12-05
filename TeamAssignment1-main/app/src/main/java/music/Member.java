
package music;

// Member merupakan child class dari User
public class Member extends User {

    // Constructor Member
    public Member(String name) {
        super(name);
    }

    // Polymorphism: implementasi khusus untuk Member
    @Override
    public void tampilkanAkses() {
        System.out.println("Member " + getName()
                + " memiliki akses melihat dan mencari lagu.");
    }

    // Member melihat seluruh daftar lagu
    public void lihatPlaylist(Playlist playlist) {
        playlist.tampilkanLagu();
    }

    // Member mencari lagu berdasarkan judul
    public void cariLagu(Playlist playlist, String title) {

        System.out.println("\nMember " + getName()
                + " sedang mencari lagu.");

        playlist.cariLagu(title);
    }
}