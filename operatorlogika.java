import java.util.Scanner;

/**
 * operatorlogika
 */
public class operatorlogika {
    public static void main(String[] args) {

        // inputan
        Scanner nama = new Scanner(System.in);
        int kategori, barang, hrg_barang, jmlh_barang, total;
        String nm_barang, nota;

        System.out.print("----Kantin Kanesa----"
                + "\n---------------------"
                + "\n1. Alat Tulis"
                + "\n2. Makanan & Minuman"
                + "\n");
        kategori = nama.nextInt();

        // operator logika
        System.out.print((kategori == 1) ? "---Alat Tulis--"
                + "\n1. Bolpoint\t: 6000"
                + "\n2. Buku Tulis\t: 5000"
                + "\nMau Beli Apa?"
                : (kategori == 2) ? "---Makanan & Minuman--"
                + "\n1. Air Mineral\t: 3000"
                + "\n2. Es krim\t: 10000"
                + "\nMau Beli Apa?"
                : "Maaf Tidak Ada Pilihan!!!");
        barang = nama.nextInt();

        // seleksi nama dan harga barang
        nm_barang = (kategori == 1 && barang == 1) ? "Bolpoint" :
                    (kategori == 1 && barang == 2) ? "Buku Tulis" :
                    (kategori == 2 && barang == 1) ? "Air Mineral" :
                    (kategori == 2 && barang == 2) ? "Es Krim"
                    : "Tidak Ada Pilihan!!";

        hrg_barang = (kategori == 1 && barang == 1) ? 6000 :
                     (kategori == 1 && barang == 2) ? 5000 :
                     (kategori == 2 && barang == 1) ? 3000 :
                     (kategori == 2 && barang == 2) ? 10000
                     : 0;

        // menambahkan jumlah barang
        System.out.print("\nMau beli berapa? ");
        jmlh_barang = nama.nextInt();

        // rumus total
        total = hrg_barang * jmlh_barang;

        // nota (pakai >= supaya diskon berlaku untuk total 50000 ke atas)
        nota = (total >= 50000)
                ? "---nota--"
                + "\nbarang\t\t: " + nm_barang
                + "\nharga satuan\t: " + hrg_barang
                + "\njumlah\t\t: " + jmlh_barang
                + "\ntotal\t\t: " + total
                + "\ndiskon (10%)\t: " + (total * 0.1)
                + "\ntotal akhir\t: " + (total - (total * 0.1))
                : "---nota--"
                + "\nbarang\t\t: " + nm_barang
                + "\nharga satuan\t: " + hrg_barang
                + "\njumlah\t\t: " + jmlh_barang
                + "\ntotal akhir\t: " + total;

        System.out.println(nota);

        nama.close();
    }
}