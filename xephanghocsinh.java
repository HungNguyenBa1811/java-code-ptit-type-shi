import java.util.*;

class HS {
    private String id, name, rankName;
    private double dtb;
    private int rank;
    private static int i = 1;
    public HS(String name, double dtb){
        this.id = String.format("HS%02d", i++);
        this.name = name;
        this.dtb = dtb;
        this.rankName = calcRankName(dtb);
    }
    private String calcRankName(double x) {
        if(x >= 9) return "Gioi";
        if(x >= 7) return "Kha";
        if(x >= 5) return "Trung Binh";
        return "Yeu";
    }
    public double getDtb() {
        return dtb;
    }
    public int getRank() {
        return rank;
    }
    public void setRank(int rank) {
        this.rank = rank;
    }
    @Override
    public String toString() {
        return id + " " + name + " " + dtb + " " + rankName + " " + rank;
    }
}

public class xephanghocsinh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HS[] a = new HS[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new HS(sc.nextLine(), sc.nextDouble());
        }
        HS[] b = a.clone();
        Arrays.sort(b, (HS o1, HS o2) -> {
            return -Double.compare(o1.getDtb(), o2.getDtb());
        });
        for (int i = 0; i < n; i++) {
            if (i > 0 && b[i].getDtb() == b[i - 1].getDtb())
                b[i].setRank(b[i - 1].getRank());
            else
                b[i].setRank(i + 1);
        }
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
