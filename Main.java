public class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("98765", "Mikel Project");
        System.out.println("=== DATA AKUN ===");
        System.out.println("Nama: " + acc.getOwnerName());
        System.out.println("Saldo awal: " + acc.getBalance());
        System.out.println("\n=== TRANSAKSI ===");
        acc.addMoney(300000);
        acc.addMoney(0);
        acc.takeMoney(500000);
        acc.takeMoney(100000);
        System.out.println("\n=== SALDO AKHIR ===");
        System.out.println("Saldo: " + acc.getBalance());
    }
}
