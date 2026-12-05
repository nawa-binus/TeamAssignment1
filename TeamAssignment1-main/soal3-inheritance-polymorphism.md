# Soal 3: Penerapan Inheritance dan Polymorphism

Bagian ini menjelaskan bagaimana konsep inheritance dan polymorphism diterapkan dalam sistem manajemen playlist musik, dengan merujuk langsung pada kode di repositori (`app/src/main/java/music/`) serta literatur tentang pemrograman berorientasi objek.

## 1. Landasan Teori

### 1.1 Inheritance

Taivalsaari (1996) menyebut inheritance sebagai fitur yang umumnya dianggap membedakan pemrograman berorientasi objek dari paradigma lain, meskipun para peneliti belum sepakat tentang makna dan cara pemakaiannya. Dalam artikel yang sama, ia menjelaskan bahwa inheritance punya beberapa peran, misalnya sebagai sarana spesialisasi konsep dan sebagai sarana berbagi atau memakai ulang kode.

Liskov (1987) memandang inheritance sebagai cara untuk menghubungkan satu implementasi abstraksi data dengan implementasi lain secara hierarkis. Menurutnya, abstraksi data tetap merupakan gagasan yang lebih penting, sedangkan hierarki memperluas manfaatnya dalam situasi tertentu.

### 1.2 Polymorphism

Cardelli dan Wegner (1985) membagi polymorphism menjadi dua kelompok besar:

| Kelompok | Jenis | Ciri | Contoh di Java |
|---|---|---|---|
| Universal | Parametric | Satu fungsi bekerja seragam untuk banyak tipe melalui parameter tipe | Generics, misalnya `List<T>` |
| Universal | Inclusion | Satu nilai termasuk ke beberapa tipe yang berhubungan secara inklusi (subtipe) | Objek subclass dipakai sebagai tipe superclass |
| Ad hoc | Overloading | Satu nama dipakai untuk beberapa fungsi berbeda | Method sama nama, beda parameter |
| Ad hoc | Coercion | Konversi tipe otomatis | `int` diubah menjadi `double` |

Menurut Cardelli dan Wegner (1985), inclusion polymorphism adalah bentuk yang menjadi ciri sistem tipe berorientasi objek. Jenis inilah yang dipakai dalam sistem playlist ini.

### 1.3 Liskov Substitution Principle

Liskov (1987) memperkenalkan gagasan bahwa objek subtipe harus dapat menggantikan objek supertipe tanpa mengubah perilaku program yang benar. Gagasan ini kemudian diformalkan oleh Liskov dan Wing (1994), yang menjelaskan bahwa dalam sebuah hierarki, supertipe menangkap perilaku yang dimiliki bersama oleh semua subtipenya. Prinsip ini menjadi tolok ukur apakah inheritance dipakai dengan tepat.

## 2. Struktur Class dalam Sistem

```
               User
     - name : String (private)
     + getName()
     + tampilkanAkses()
            /        \
       Admin          Member
 + tampilkanAkses()  + tampilkanAkses()
 + tambahLagu()      + lihatPlaylist()
 + lihatPlaylist()   + cariLagu()
```

| Class | Peran | Method yang dimiliki |
|---|---|---|
| `User` | Superclass | `getName()`, `tampilkanAkses()` |
| `Admin` | Subclass dari User | `tampilkanAkses()` (override), `tambahLagu()`, `lihatPlaylist()` |
| `Member` | Subclass dari User | `tampilkanAkses()` (override), `lihatPlaylist()`, `cariLagu()` |

## 3. Penerapan Inheritance

Class `Admin` dan `Member` dideklarasikan dengan `extends User`. Keduanya mewarisi atribut `name`, getter `getName()`, dan method `tampilkanAkses()`.

```java
// User.java
public class User {
    private String name;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void tampilkanAkses() {
        System.out.println("Akses pengguna umum.");
    }
}
```

```java
// Admin.java
public class Admin extends User {
    public Admin(String name) {
        super(name);
    }
    // ...
}

// Member.java
public class Member extends User {
    public Member(String name) {
        super(name);
    }
    // ...
}
```

Ada tiga hal yang perlu dicatat dari implementasi ini.

**Pertama, inheritance berjalan berdampingan dengan enkapsulasi.** Snyder (1986) menunjukkan bahwa di banyak bahasa berorientasi objek, inheritance justru melemahkan enkapsulasi, karena subclass biasanya diberi akses yang lebih longgar ke bagian dalam superclass. Gamma dkk. (1994) juga mencatat anggapan bahwa inheritance "breaks encapsulation" karena subclass terpapar detail implementasi parent-nya. Dalam sistem ini, risiko tersebut dikurangi dengan menjadikan atribut `name` bersifat `private`. Subclass tidak dapat mengaksesnya secara langsung. Nilainya diteruskan ke constructor superclass melalui `super(name)` dan dibaca kembali lewat `getName()`.

**Kedua, subclass melakukan spesialisasi.** Selain mewarisi fitur dasar, setiap subclass menambahkan method sesuai perannya. `Admin` memiliki `tambahLagu()` yang memasukkan objek `Song` ke array di class `Playlist`, sedangkan `Member` memiliki `cariLagu()` yang mencari lagu berdasarkan judul. Pembagian ini sesuai dengan deskripsi tugas yang membedakan hak Admin Playlist dan Pengguna Playlist.

**Ketiga, sistem mudah dikembangkan.** Jika nanti dibutuhkan peran baru, misalnya `Guest`, class tersebut cukup dibuat dengan `extends User` tanpa menulis ulang atribut dan constructor dasarnya.

## 4. Penerapan Polymorphism

Method `tampilkanAkses()` didefinisikan di `User` dengan implementasi umum, lalu di-override di `Admin` dan `Member` menggunakan anotasi `@Override`.

```java
// Admin.java
@Override
public void tampilkanAkses() {
    System.out.println("Admin " + getName()
            + " memiliki akses menambahkan dan melihat lagu.");
}

// Member.java
@Override
public void tampilkanAkses() {
    System.out.println("Member " + getName()
            + " memiliki akses melihat dan mencari lagu.");
}
```

Aturan overriding pada Java diatur dalam *Java Language Specification* §8.4.8.1 (Gosling dkk., 2021). Anotasi `@Override` sendiri diatur dalam §9.6.4.4: jika method yang diberi anotasi ini ternyata tidak meng-override method dari supertipe, compiler akan menghasilkan error. Spesifikasi tersebut menjelaskan bahwa anotasi ini dibuat untuk mendeteksi sejak awal kesalahan ketika programmer tidak sengaja melakukan overloading padahal maksudnya overriding.

Polymorphism paling terlihat ketika objek-objek subclass disimpan dalam satu struktur data bertipe superclass. Contoh berikut menyimpan objek `Admin` dan `Member` dalam array `User[]`:

```java
User[] users = { new Admin("Nawa"), new Member("Agnes") };

for (User u : users) {
    u.tampilkanAkses();
}
```

Output:

```
Admin Nawa memiliki akses menambahkan dan melihat lagu.
Member Agnes memiliki akses melihat dan mencari lagu.
```

Meskipun variabel `u` bertipe `User`, Java menjalankan versi `tampilkanAkses()` milik objek aslinya. Menurut *Java Language Specification* §15.12.4.4 (Gosling dkk., 2021), pemanggilan method instance memakai *dynamic method lookup*. Pencarian dimulai dari class sebenarnya dari objek target saat runtime. Jika class itu punya method yang meng-override method yang dipanggil, method itulah yang dijalankan. Jika tidak, pencarian naik ke superclass. Karena itu, `u.tampilkanAkses()` menjalankan versi `Admin` untuk objek Admin dan versi `Member` untuk objek Member.

Contoh ini juga menunjukkan hubungan antara struktur data dan OOP yang menjadi tujuan tugas. Array `User[]` dapat menampung objek dengan perilaku berbeda karena semuanya termasuk tipe `User`, sesuai konsep inclusion polymorphism dari Cardelli dan Wegner (1985). Prinsip yang sama berlaku pada array `Song[]` di class `Playlist`, yang menyimpan kumpulan objek lagu dengan kapasitas tetap dan diakses melalui indeks.

## 5. Evaluasi Desain

Berdasarkan literatur di atas, ada beberapa catatan untuk pengembangan berikutnya:

1. **Duplikasi method `lihatPlaylist()`.** Method ini ditulis dengan isi yang sama di `Admin` dan `Member`. Sesuai pandangan Liskov dan Wing (1994) bahwa supertipe menangkap perilaku yang dimiliki bersama oleh subtipenya, method yang dimiliki kedua peran ini lebih tepat dipindahkan ke `User`.
2. **`User` dapat dijadikan abstract class.** Saat ini `User` masih bisa dibuat sebagai objek biasa, padahal dalam sistem hanya ada peran Admin dan Member. Gamma dkk. (1994) menganjurkan prinsip "program to an interface, not an implementation". Menjadikan `User` sebagai `abstract class` dengan `tampilkanAkses()` sebagai method abstract membuat `User` berfungsi sebagai antarmuka bersama, dan setiap subclass wajib menyediakan implementasinya sendiri.
3. **Kesesuaian dengan Liskov Substitution Principle.** Override `tampilkanAkses()` di kedua subclass tetap menjalankan fungsi yang sama dengan versi superclass, yaitu menampilkan hak akses pengguna. Artinya, objek `Admin` dan `Member` dapat menggantikan `User` tanpa mengubah makna program, sehingga penggunaan inheritance di sistem ini sudah tepat.

## 6. Kesimpulan

Inheritance diterapkan melalui hubungan `Admin` dan `Member` sebagai subclass dari `User`, sehingga atribut dan method dasar cukup ditulis sekali dan tiap subclass dapat menambahkan perilaku sesuai perannya, tanpa mengorbankan enkapsulasi. Polymorphism diterapkan melalui overriding method `tampilkanAkses()`, yang menghasilkan perilaku berbeda sesuai tipe objek walaupun dipanggil lewat referensi bertipe `User`, berkat mekanisme dynamic method lookup di Java. Kedua konsep ini, ditambah penggunaan array sebagai wadah objek, membuat sistem playlist lebih terstruktur, mudah dirawat, dan siap dikembangkan.

## Daftar Pustaka

Cardelli, L., & Wegner, P. (1985). On understanding types, data abstraction, and polymorphism. *ACM Computing Surveys, 17*(4), 471–522. https://doi.org/10.1145/6041.6042

Gamma, E., Helm, R., Johnson, R., & Vlissides, J. (1994). *Design patterns: Elements of reusable object-oriented software*. Addison-Wesley.

Gosling, J., Joy, B., Steele, G., Bracha, G., Buckley, A., Smith, D., & Bierman, G. (2021). *The Java® language specification: Java SE 17 edition*. Oracle America. https://docs.oracle.com/javase/specs/jls/se17/html/

Liskov, B. (1987). Keynote address: Data abstraction and hierarchy. In *Addendum to the Proceedings on Object-Oriented Programming Systems, Languages and Applications (OOPSLA '87)* (pp. 17–34). ACM. https://doi.org/10.1145/62138.62141

Liskov, B. H., & Wing, J. M. (1994). A behavioral notion of subtyping. *ACM Transactions on Programming Languages and Systems, 16*(6), 1811–1841. https://doi.org/10.1145/197320.197383

Snyder, A. (1986). Encapsulation and inheritance in object-oriented programming languages. In *Proceedings of the Conference on Object-Oriented Programming Systems, Languages and Applications (OOPSLA '86)* (pp. 38–45). ACM. https://doi.org/10.1145/28697.28702

Taivalsaari, A. (1996). On the notion of inheritance. *ACM Computing Surveys, 28*(3), 438–479. https://doi.org/10.1145/243439.243441
