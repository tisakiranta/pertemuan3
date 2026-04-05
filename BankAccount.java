public class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;
    public BankAccount(String accNum, String name) {
        accountNumber = accNum;
        ownerName = name;
        balance = 0.0;
    }
    public String getOwnerName() {
        return ownerName;
    }
    public double getBalance() {
        return balance;
    }
    public void addMoney(double amount) {
        if (amount <= 0) {
            System.out.println("[GAGAL] Nominal harus lebih dari 0");
            return;
        }
        balance += amount;
        System.out.println("[OK] Saldo bertambah: " + amount);
    }
    public void takeMoney(double amount) {
        if (amount <= 0) {
            System.out.println("[GAGAL] Nominal tidak valid");
            return;
        }

        if (amount > balance) {
            System.out.println("[GAGAL] Saldo tidak mencukupi");
            return;
        }

        balance -= amount;
        System.out.println("[OK] Berhasil tarik: " + amount);
    }
}
