package music;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test void tambahLaguMenolakSaatArrayPenuh() {
        Playlist playlist = new Playlist(2);
        assertTrue(playlist.tambahLagu(new Lagu("A", "X", 3.0)));
        assertTrue(playlist.tambahLagu(new Lagu("B", "Y", 4.0)));
        assertFalse(playlist.tambahLagu(new Lagu("C", "Z", 5.0)));
        assertEquals(2, playlist.getJumlahLagu());
    }

    @Test void cariLaguTidakPekaHurufBesarKecil() {
        Playlist playlist = new Playlist(3);
        playlist.tambahLagu(new Lagu("Imagine", "John Lennon", 3.05));
        assertNotNull(playlist.cariLagu("imagine"));
        assertNull(playlist.cariLagu("Yellow"));
    }

    @Test void rataRataDurasi() {
        Playlist playlist = new Playlist(3);
        assertEquals(0.0, playlist.hitungRataRataDurasi());
        playlist.tambahLagu(new Lagu("A", "X", 3.0));
        playlist.tambahLagu(new Lagu("B", "Y", 4.0));
        assertEquals(3.5, playlist.hitungRataRataDurasi(), 1e-9);
    }
}
