import java.util.*;

class MH {
    private String id, name, unit; 
    private long buy, sell, profit;
    public MH(String id, String name, String unit, long buy, long sell) {
        this.id = id;
        this.name = name;
        this.unit = unit;
        this.buy = buy;
        this.sell = sell;
        this.profit = sell - buy;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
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
    public long getBuy() {
        return buy;
    }
    public void setBuy(long buy) {
        this.buy = buy;
    }
    public long getSell() {
        return sell;
    }
    public void setSell(long sell) {
        this.sell = sell;
    }
    public long getProfit() {
        return profit;
    }
    public void setProfit(long profit) {
        this.profit = profit;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %d %d %d", id, name, unit, buy, sell, sell - buy);
    }
}

public class danhsachmathang {
    public static String createName(int x, String s) {
        if (x < 10)
            return s + "00" + x;
        if (x < 100)
            return s + "0" + x;
        return s + x;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        MH[] a = new MH[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new MH(createName(i + 1, "MH"), sc.nextLine(), sc.nextLine(), sc.nextLong(), sc.nextLong());
        }
        Arrays.sort(a, (MH o1, MH o2) -> {
            if (o1.getProfit() == o2.getProfit())
                return o1.getId().compareTo(o2.getId());
            return -Long.compare(o1.getProfit(), o2.getProfit());
        });
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
