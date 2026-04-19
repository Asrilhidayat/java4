// Bank.java
public class Bank {

    // Method Overloading - variasi 1
    public void transferUang(int jumlah, String rekeningTujuan) {
        System.out.println("=== Transfer Sesama Bank ===");
        System.out.println("Jumlah      : Rp " + jumlah);
        System.out.println("Rek. Tujuan : " + rekeningTujuan);
        System.out.println("Status      : Berhasil!");
    }

    // Method Overloading - variasi 2
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        System.out.println("=== Transfer Beda Bank ===");
        System.out.println("Jumlah      : Rp " + jumlah);
        System.out.println("Rek. Tujuan : " + rekeningTujuan);
        System.out.println("Bank Tujuan : " + bankTujuan);
        System.out.println("Status      : Berhasil!");
    }

    // Method Overloading - variasi 3
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan, String berita) {
        System.out.println("=== Transfer dengan Berita ===");
        System.out.println("Jumlah      : Rp " + jumlah);
        System.out.println("Rek. Tujuan : " + rekeningTujuan);
        System.out.println("Bank Tujuan : " + bankTujuan);
        System.out.println("Berita      : " + berita);
        System.out.println("Status      : Berhasil!");
    }

    // Method sukuBunga
    public void sukuBunga() {
        System.out.println("Suku Bunga standar adalah 3%");
    }
}