import java.util.*;

class LopHP {
    private String ma, ten, nhom, gv;
    public LopHP(String ma, String ten, String nhom, String gv) {
        this.ma = ma;
        this.ten = ten;
        this.nhom = nhom;
        this.gv = gv;
    }
    public String getMa() {
        return ma;
    }
    public String getTen() {
        return ten;
    }
    public String getNhom() {
        return nhom;
    }
    public String getGv() {
        return gv;
    }
    @Override
    public String toString() {
        return ma + " " + ten + " " + nhom;
    }
}

class NhomLopHP {
    private String ma;
    private ArrayList<LopHP> lop;
    private int count;
    public NhomLopHP(String ma) {
        this.ma = ma;
        this.lop = new ArrayList<>();
        this.count = 0;
    }
    public void addLop(LopHP x) {
        lop.add(x);
        count += 1;
    }
    public String getMa() {
        return ma;
    }
    public int getCount() {
        return count;
    }
    @Override
    public String toString() {
        String res = new String();
        res += String.format("Danh sach cho giang vien %s:\n", lop.get(0).getGv());
        for (int i = 0; i < count; i++) {
            res += lop.get(i).toString() + "\n";
        }
        return res;
    }
}

public class lophocphan2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        LopHP[] a = new LopHP[n];
        for (int i = 0; i < n; i++) {
            a[i] = new LopHP(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
        }
        Arrays.sort(a, (LopHP o1, LopHP o2) -> {
            if(o1.getMa().equals(o2.getMa()))
                return o1.getNhom().compareTo(o2.getNhom());
            return o1.getMa().compareTo(o2.getMa());
        });
        int m = sc.nextInt();
        sc.nextLine();
        while (m-- > 0) {
            String s = sc.nextLine();
            NhomLopHP u = new NhomLopHP(s);
            for (int i = 0; i < n; i++) {
                if (a[i].getGv().equals(s)) {
                    u.addLop(a[i]);
                }
            }   
            System.out.print(u);
        }
        sc.close();
    }
    // Biden
}
