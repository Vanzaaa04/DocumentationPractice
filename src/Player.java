/**
 * Kelas yang merepresentasikan data seorang pemain (Player).
 * Kelas ini bertanggung jawab untuk menyimpan (encapsulate) informasi
 * terkait pemain, seperti nama dan skor, serta menyediakan method
 * untuk mengakses dan memodifikasi data tersebut.
 *
 * @author Ariel Ardiansyah
 * @version 1.1 (Menunjukkan versi setelah refactoring)
 */
public class Player {

    // HASIL #4 (Encapsulate Field)
    /** Nama dari pemain. */
    private String name;

    /** Skor saat ini yang dimiliki oleh pemain. */
    private int score;

    private int lives; // <-- FITUR BARU: Menambah variabel nyawa

    /**
     * Constructor untuk membuat objek Player baru.
     * Skor awal pemain akan otomatis diatur ke 0.
     *
     * @param name Nama yang akan diberikan kepada pemain baru.
     */
    public Player(String name) {
        this.name = name;
        this.score = 0;
        this.lives = 3; // <-- FITUR BARU: Inisialisasi nyawa
    }

    // --- Getter dan Setter ---

    /**
     * Mengambil (get) nama pemain.
     *
     * @return String nama pemain.
     */
    public String getName() { return this.name; }

    /**
     * Mengambil (get) skor pemain saat ini.
     *
     * @return integer skor pemain.
     */
    public int getScore() { return this.score; }

    /**
     * Mengatur (set) skor pemain ke nilai yang baru.
     *
     * @param score Nilai skor baru yang akan disimpan.
     */
    public void setScore(int score) { this.score = score; }



    /**
     * Menampilkan informasi pemain (nama dan skor) ke konsol.
     * Method ini dipindahkan dari kelas Game untuk encapsulation yang lebih baik.
     */
    // HASIL #6 (Move Method): Method dipindah dari Game ke sini.
    public void displayInfo() {
        System.out.println("--- Info Pemain ---");
        System.out.println("Nama : " + this.name);
        System.out.println("Skor : " + this.score);
        System.out.println("Nyawa: " + this.lives); // <-- FITUR BARU: Menampilkan nyawa
        System.out.println("-------------------");
    }
}