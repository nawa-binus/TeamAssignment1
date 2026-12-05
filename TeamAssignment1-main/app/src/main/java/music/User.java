
package music;

// Parent class untuk Admin dan Member
public class User {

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