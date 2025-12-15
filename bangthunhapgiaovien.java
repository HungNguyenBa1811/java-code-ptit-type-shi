import java.util.*;

class GV {
    private String id, name, chucvu;
    private long lcb;
    public GV(String id, String name, long lcb) {
        this.id = id;
        this.name = name;
        this.lcb = lcb;
        this.chucvu = calcChucvu();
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
    public long getLcb() {
        return lcb;
    }
    public void setLcb(long lcb) {
        this.lcb = lcb;
    }
    public String getChucvu() {
        return chucvu;
    }
    private String calcChucvu() {
        return id.substring(0, 2);
    }
    public long getMul() {
        return Long.parseLong(id.substring(2, 4));
    }
    public long getExt() {
        if (chucvu.equals("HT")) return 2000000;
        if (chucvu.equals("HP")) return 900000;
        return 500000;
    }

    @Override
    public String toString() {
        long mul = getMul();
        long ext = getExt();
        return String.format("%s %s %d %d %d", id, name, mul, ext, lcb * mul + ext);
    }
}

public class bangthunhapgiaovien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        GV[] a = new GV[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new GV(sc.nextLine(), sc.nextLine(), sc.nextLong());
        }
        int ht = 0, hp = 0;
        for (int i = 0; i < n; i++) {
            if ((ht >= 1 && a[i].getChucvu().equals("HT")) || (hp >= 2 && a[i].getChucvu().equals("HP")))
                continue; 
            if(a[i].getChucvu().equals("HT")) ht++;
            else if(a[i].getChucvu().equals("HP")) hp++;
            System.out.println(a[i]);
        }
        sc.close();
    }
    // Biden
}