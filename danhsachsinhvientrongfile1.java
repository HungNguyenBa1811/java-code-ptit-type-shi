import java.util.*;
import java.io.*;

class SV1{
    private String ma, ten, lop, email;
    public SV1(String ma, String ten, String lop, String email) {
        this.ma = ma;
        this.ten = ten;
        this.lop = lop;
        this.email = email;
        chuanhoaten();
    }
    private void chuanhoaten() {
        String s = new String();
        String[] w = ten.trim().split("\\s+");
        for (int i = 0; i < w.length; i++) {
            s += w[i].substring(0, 1).toUpperCase() + w[i].substring(1).toLowerCase() + " ";
        }
        ten = s;
    }
    public String getMa() {
        return ma;
    }
    @Override
    public String toString(){
        return ma + " " + ten + " " + lop + " " + email;
    }
}

public class danhsachsinhvientrongfile1 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int n = sc.nextInt();
        sc.nextLine();
        ArrayList<SV1> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            a.add(new SV1(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
        }
        Collections.sort(a, (o1, o2) -> o1.getMa().compareTo(o2.getMa()));
        for (SV1 x : a) System.out.println(x);
        sc.close();
    }
    // Biden
}
