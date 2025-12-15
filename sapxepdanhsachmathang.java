import java.util.*;

class MH {
    private String name, unit; 
    private double buy, sell, profit;
    private int id;
    static int i = 1;
    public MH(String name, String unit, double buy, double sell) {
        this.id = i++;
        this.name = name;
        this.unit = unit;
        this.buy = buy;
        this.sell = sell;
        this.profit = sell - buy;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getUnit() {
        return unit;
    }
    public void setUnit(String unit) {
        this.unit = unit;
    }
    public double getBuy() {
        return buy;
    }
    public void setBuy(double buy) {
        this.buy = buy;
    }
    public double getSell() {
        return sell;
    }
    public void setSell(double sell) {
        this.sell = sell;
    }
    public double getProfit() {
        return profit;
    }
    public void setProfit(double profit) {
        this.profit = profit;
    }
    @Override
    public String toString() {
        return String.format("%d %s %s %.2f", id, name, unit, sell - buy);
    }
}

public class sapxepdanhsachmathang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        MH[] a = new MH[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new MH(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble());
        }
        Arrays.sort(a, (MH o1, MH o2) -> -Double.compare(o1.getProfit(), o2.getProfit()));
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
