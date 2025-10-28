/**
 * Kelas utama yang mengelola dan menjalankan logika inti permainan.
 * Kelas ini bertanggung jawab untuk memproses skor pemain dan
 * bertindak sebagai titik masuk (entry point) aplikasi.
 *
 * @author Ariel Ardiansyah
 * @version 1.1 (Menunjukkan versi setelah refactoring)
 */
public class Game {

    /** Nilai bonus dasar yang diberikan saat kalkulasi skor. */
    // HASIL #3 (Introduce Constant)
    private static final int BASE_BONUS = 100;

    /** Biaya administrasi yang dikurangkan saat kalkulasi skor. */
    // HASIL #5 (Replace Magic Number with Constant)
    private static final int ADMIN_FEE = 5;


    /**
     * Menghitung dan memperbarui skor akhir seorang pemain.
     * Method ini memanggil {@link #getNewScore(int)} untuk mendapatkan
     * skor baru, lalu menyimpannya ke objek Player.
     *
     * @param player Objek pemain yang skornya akan diperbarui.
     */
    public void calculateScore(Player player) {
        int skorBaru = getNewScore(player.getScore()); // Memanggil method hasil ekstraksi
        player.setScore(skorBaru);
    }

    /**
     * Method helper privat untuk menghitung skor baru.
     * Perhitungan didasarkan pada skor saat ini ditambah bonus dasar
     * dan dikurangi biaya admin.
     *
     * @param currentScore Skor pemain saat ini (sebelum kalkulasi).
     * @return Nilai skor yang baru setelah ditambah bonus dan dikurangi biaya.
     */
    // HASIL #1 (Extract Method): Method baru hasil ekstraksi dari logika skor.
    private int getNewScore(int currentScore) {
        int scoreWithBonus = currentScore + BASE_BONUS; // Menggunakan konstanta
        return scoreWithBonus - ADMIN_FEE;              // Menggunakan konstanta
    }

    /**
     * Method utama (entry point) untuk menjalankan aplikasi permainan.
     * Membuat instance pemain dan permainan, lalu menjalankan
     * kalkulasi skor dan menampilkan hasilnya.
     *
     * @param args Argumen baris perintah (command-line arguments), tidak digunakan.
     */
    public static void main(String[] args) {
        Player player1 = new Player("Ariel");
        Game game = new Game();

        game.calculateScore(player1);

        // HASIL #2 (Inline Variable): Variabel 'skorUntukDitampilkan' dihilangkan.
        // System.out.println("Skor akhir yang tercatat: " + player1.getScore()); // Baris lama

        player1.displayInfo(); // <-- FITUR BARU: Memanggil displayInfo agar nyawa terlihat
    }
}