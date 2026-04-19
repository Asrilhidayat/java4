// BankBCA.java
public class BankBCA extends Bank {

    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga dari BCA adalah : 4.5%");
    }

    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        bankTujuan = "BCA"; // Dipaksa jadi BCA
        System.out.println("=== Transfer via BCA ===");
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
        if (bankTujuan.equals("BCA")) return 0;      // sesama BCA gratis
        else if (bankTujuan.equals("BNI")) return 6500;
        else return 7500;
    }
}