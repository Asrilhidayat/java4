// BankBNI.java
public class BankBNI extends Bank {

    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga dari BNI adalah : 4%");
    }

    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        bankTujuan = "BNI"; // Dipaksa jadi BNI
        System.out.println("=== Transfer via BNI ===");
        System.out.println("Jumlah      : Rp " + jumlah);
        System.out.println("Rek. Tujuan : " + rekeningTujuan);
        System.out.println("Bank Tujuan : " + bankTujuan);
        // BONUS: Biaya transfer
        int biaya = hitungBiayaTransfer(bankTujuan);
        System.out.println("Biaya Admin : Rp " + biaya);
        System.out.println("Total       : Rp " + (jumlah + biaya));
        System.out.println("Status      : Berhasil!");
    }

    public int hitungBiayaTransfer(String bankTujuan) {
        if (bankTujuan.equals("BNI")) return 0;      // sesama BNI gratis
        else if (bankTujuan.equals("BCA")) return 6500;
        else return 7500;
    }
}