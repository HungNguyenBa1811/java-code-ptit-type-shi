import java.util.*;

class Account {
    private int id, balance;
    private String name;
    private static int i = 1;
    public Account(String name) {
        this.id = i++;
        this.name = name;
    }
    public Account(String name, int balance) {
        this.id = i++;
        this.name = name;
        this.balance = balance;
    }
    public int getId() {
        return id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public int getBalance() {
        return balance;
    }
    public void deposit(int amount) {
        this.balance += amount;
    }
    public void withdraw(int amount) {
        if (this.balance < amount)
            System.out.println("That amount exceeds your current balance.");
        else
            this.balance -= amount;
    }
    public void display() {
        System.out.println("id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

public class shitass {
    public static void printMainMenu() {
        System.out.println("===== BANK MENU =====");
        System.out.println("1. Nạp tiền");
        System.out.println("2. Rút tiền");
        System.out.println("3. In số dư");
        System.out.println("4. Thoát");
        System.out.print("Chọn chức năng: ");
    }
    public static void printDepositMenu() {
        System.out.println("=== NẠP TIỀN ===");
        System.out.print("Nhập số tiền muốn nạp: ");
    }
    public static void printWithdrawMenu() {
        System.out.println("=== RÚT TIỀN ===");
        System.out.print("Nhập số tiền muốn rút: ");
    }
    public static void printBalance() {
        System.out.println("=== SỐ DƯ HIỆN TẠI ===");
    }
    public static void printExit() {
        System.out.println("Cảm ơn bạn đã sử dụng dịch vụ!");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập tên của bạn: ");
        Account a = new Account(sc.nextLine());
        int amount;
        while (true) {
            printMainMenu();
            int choice = sc.nextInt();
            boolean leave = false;
            switch (choice) {
                case 1:
                    printDepositMenu();
                    amount = sc.nextInt();
                    a.deposit(amount);
                    break;
                case 2:
                    printWithdrawMenu();
                    amount = sc.nextInt();
                    a.withdraw(amount);
                    break;
                case 3:
                    printBalance();
                    a.display();
                    break;
                case 4:
                    printExit();
                    leave = true;
                    break;
                default:
                    System.out.println("Vui lòng nhập lại.");
                    break;
            }
            if (leave) break;
        }
        sc.close();
    }
    // Biden
}
