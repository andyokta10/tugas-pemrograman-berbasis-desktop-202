import java.util.Scanner;

public class Menu {
    String nama;
    double harga;
    String kategori;

    public Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

class Main {
    /**
     * @param args
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Menu [] daftarMenu = {
            new Menu("Mie Ayam", 10000, "Makanan"),
            new Menu("Bakso", 15000, "Makanan"),
            new Menu("Nasi Goreng", 20000, "Makanan"),
            new Menu("Sate", 30000, "Makanan"),
            new Menu("Es teh", 5000, "Minuman"),
            new Menu("Es Jeruk", 8000, "Minuman"),
            new Menu("Kopi", 10000, "Minuman"),
            new Menu("Degan", 15000, "Minuman")
        };
        System.out.println("--- DAFTAR MENU RESTORAN ---");
        System.out.println("[MAKANAN]");
        System.out.println("1. " + daftarMenu[0].nama + " - Rp " + daftarMenu[0].harga);
        System.out.println("2. " + daftarMenu[1].nama + " - Rp " + daftarMenu[1].harga);
        System.out.println("3. " + daftarMenu[2].nama + " - Rp " + daftarMenu[2].harga);
        System.out.println("4. " + daftarMenu[3].nama + " - Rp " + daftarMenu[3].harga);

        System.out.println("[MINUMAN]");
        System.out.println("5. " + daftarMenu[4].nama + " - Rp " + daftarMenu[4].harga);
        System.out.println("6. " + daftarMenu[5].nama + " - Rp " + daftarMenu[5].harga);
        System.out.println("7. " + daftarMenu[6].nama + " - Rp " + daftarMenu[6].harga);
        System.out.println("8. " + daftarMenu[7].nama + " - Rp " + daftarMenu[7].harga);

        System.out.println("Masukkan pesanan (maks 4 pesanan). Ketik '-' jika tidak ada pesanan");

        String nama1 = "-", nama2 = "-", nama3 = "-", nama4 = "-";
        int qty1 = 0, qty2 = 0, qty3 = 0, qty4 = 0;

        System.out.print("Pesanan 1:"); nama1 = input.nextLine();
        if (!nama1.equals("-")) {System.out.print("Jumlah:"); qty1 = input.nextInt(); input.nextLine();}
        System.out.print("Pesanan 2:"); nama2 = input.nextLine();
        if (!nama2.equals("-")) {System.out.print("Jumlah:"); qty2 = input.nextInt(); input.nextLine();}
        System.out.print("Pesanan 3:"); nama3 = input.nextLine();
        if (!nama3.equals("-")) {System.out.print("Jumlah:"); qty3 = input.nextInt(); input.nextLine();}
        System.out.print("Pesanan 4:"); nama4 = input.nextLine();
        if (!nama4.equals("-")) {System.out.print("Jumlah:"); qty4 = input.nextInt(); input.nextLine();}

        double harga1 = cariHarga(nama1, daftarMenu);
        double harga2 = cariHarga(nama2, daftarMenu);
        double harga3 = cariHarga(nama3, daftarMenu);
        double harga4 = cariHarga(nama4, daftarMenu);

        double subtotal = (harga1 * qty1) + (harga2 * qty2) + (harga3 * qty3) + (harga4 * qty4);
        double pajak = subtotal * 0.1;
        double pelayanan = 20000;

        double diskon = (subtotal > 100000) ? subtotal * 0.1 : 0;
        double totalAkhir = subtotal + pajak + pelayanan - diskon;

        System.out.println("---- STRUK PESANAN ----");
        if (qty1 > 0) System.out.println(nama1 + " x " + qty1 + " = Rp " + (harga1 * qty1));
        if (qty2 > 0) System.out.println(nama2 + " x " + qty2 + " = Rp " + (harga2 * qty2));
        if (qty3 > 0) System.out.println(nama3 + " x " + qty3 + " = Rp " + (harga3 * qty3));
        if (qty4 > 0) System.out.println(nama4 + " x " + qty4 + " = Rp " + (harga4 * qty4));

        System.out.println(" ------------------------");
        System.out.println("Subtotal: Rp " + subtotal);
        System.out.println("Pajak (10%): Rp " + pajak);
        System.out.println("Pelayanan: Rp " + pelayanan);
        System.out.println("Diskon: Rp " + diskon);
        System.out.println("Total Akhir: Rp " + totalAkhir);

        if (diskon > 0) System.out.println("Diskon (10%) : - Rp" + diskon);
        System.out.println(" TOTAL BAYAR: Rp " + totalAkhir);

        if (subtotal > 50000) {
            System.out.println("-----------------------");
            System.out.println("Promo: Beli 1 Gratis 1 untuk semua minuman");
            System.out.println(" ------------------------");
        }
    }

    public static double cariHarga(String nama, Menu[] daftarMenu) {
        if (nama == null || nama.equals("-")) {
            return 0;
        }
        for (Menu m : daftarMenu) {
            if (m.nama.equalsIgnoreCase(nama)) {
                return m.harga;
            }
        }
        // jika tidak ditemukan, kembalikan 0
        return 0;
    }
}