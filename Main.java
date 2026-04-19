// Main.java
public class Main {
    public static void main(String[] args) {

        System.out.println("========== UJI KELAS BANK (OVERLOADING) ==========");
        Bank bank = new Bank();

        bank.sukuBunga();
        System.out.println();

        bank.transferUang(500000, "1234567890");
        System.out.println();

        bank.transferUang(1000000, "0987654321", "BRI");
        System.out.println();

        bank.transferUang(2000000, "1122334455", "Mandiri", "Bayar hutang");
        System.out.println();

        System.out.println("========== UJI KELAS BANK BNI (OVERRIDING) ==========");
        BankBNI bni = new BankBNI();

        bni.sukuBunga();
        System.out.println();

        bni.transferUang(750000, "1112223334", "BCA");
        System.out.println();

        System.out.println("========== UJI KELAS BANK BCA (OVERRIDING) ==========");
        BankBCA bca = new BankBCA();

        bca.sukuBunga();
        System.out.println();

        bca.transferUang(500000, "9998887776", "BNI");
        System.out.println();
    }
}