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
package music;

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
