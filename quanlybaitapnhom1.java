import java.util.*;

class SV {
    private String ma, ten, sdt;
    public SV(String ma, String ten, String sdt) {
        this.ma = ma;
        this.ten = ten;
        this.sdt = sdt;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s", ma, ten, sdt);
    }
}

class NHM {
    private ArrayList<SV> a;
    private int stt;
    public NHM(int stt) {
        this.a = new ArrayList<>();
        this.stt = stt;
    }
    public void addSV(SV x) {
        this.a.add(x);
    }
    @Override
    public String toString() {
        String res = String.format("DANH SACH NHOM %d:\n", stt);
        for (SV x : a) {
            res += x.toString() + "\n";
        }
        return res;
    }
}

class BTL {
    @SuppressWarnings("unused")
    private int stt;
    private String ten;
    private static int i = 1;
    public BTL(String ten) {
        this.stt = i++;
        this.ten = ten;
    }
    @Override
    public String toString() {
        return String.format("Bai tap dang ky: %s", ten);
    }
}

public class quanlybaitapnhom1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        NHM[] a = new NHM[m + 5];
        BTL[] b = new BTL[m + 5];
        while(n-- > 0) {
            sc.nextLine();
            SV x = new SV(sc.nextLine(), sc.nextLine(), sc.nextLine());
            int stt = sc.nextInt();
            if (a[stt] == null) a[stt] = new NHM(stt);
            a[stt].addSV(x);
        }
        sc.nextLine();
        for (int i = 1; i <= m; i++) 
            b[i] = new BTL(sc.nextLine());
        int q = sc.nextInt();
        while (q-- > 0) {
            int x = sc.nextInt();
            System.out.println(a[x].toString() + b[x].toString());
        }
        sc.close();
    }
    // Biden
}
