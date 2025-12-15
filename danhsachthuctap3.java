import java.util.*;
import java.io.*;

class SV {
    @SuppressWarnings("unused")
    private String ma, ten, lop, email;
    public SV() {}
    public SV(String ma, String ten, String lop, String email) {
        this.ma = ma;
        this.ten = chuanHoa(ten);
        this.lop = lop;
        this.email = email;
    }
    private String chuanHoa(String s) {
        String[] w = s.trim().split("\\s+");
        String res = new String();
        for (int i = 0; i < w.length; i++) {
            res += w[i].substring(0, 1).toUpperCase() + w[i].substring(1).toLowerCase() + " ";
        }
        return res.trim();
    }
    public String getMa() {
        return ma;
    }
    @Override
    public String toString() {
        return ma + " " + ten + " " + lop;
    }
}

class DN {
    private String ma, ten;
    private int sl;
    private ArrayList<SV> a;
    public DN(String ma, String ten, int sl) {
        this.ma = ma;
        this.ten = ten;
        this.sl = sl;
        this.a = new ArrayList<>();
    }
    public void addSV(SV x) {
        a.add(x);
    }
    public String getMa() {
        return ma;
    }
    @Override
    public String toString() {
        String res = String.format("DANH SACH THUC TAP TAI %s:\n", ten);
        Collections.sort(a, (o1, o2) -> o1.getMa().compareTo(o2.getMa()));
        for (int i = 0; i < Math.min(sl, a.size()); i++) {
            res += a.get(i).toString() + "\n";
        }
        return res;
    }

}

public class danhsachthuctap3 {
    public static void main(String[] args) throws Exception {
        Scanner sc1 = new Scanner(new File("SINHVIEN.in"));
        Scanner sc2 = new Scanner(new File("DN.in"));
        Scanner sc3 = new Scanner(new File("THUCTAP.in"));
        int n = sc1.nextInt();
        sc1.nextLine();
        SV[] a = new SV[n];
        for (int i = 0; i < n; i++) {
            a[i] = new SV(sc1.nextLine(), sc1.nextLine(), sc1.nextLine(), sc1.nextLine());
        }
        int m = sc2.nextInt();
        DN[] b = new DN[m];
        for (int i = 0; i < m; i++) {
            sc2.nextLine();
            b[i] = new DN(sc2.nextLine(), sc2.nextLine(), sc2.nextInt());
        }
        int p = sc3.nextInt();
        while (p-- > 0) {
            String maSv = sc3.next();
            String maDn = sc3.next();
            SV x = new SV();
            for (int i = 0; i < n; i++) {
                if(a[i].getMa().equals(maSv)) {
                    x = a[i];
                    break;
                }
            }
            for (int i = 0; i < m; i++) {
                if(b[i].getMa().equals(maDn)) {
                    b[i].addSV(x);
                    break;
                }
            }
        }

        int q = sc3.nextInt();
        while (q-- > 0) {
            String maDn = sc3.next();
            for (int i = 0; i < m; i++) {
                if(b[i].getMa().equals(maDn)) {
                    System.out.print(b[i]);
                }
            }
        }
        sc1.close();
        sc2.close();
        sc3.close();
    }
    // Biden
}