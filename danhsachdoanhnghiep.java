import java.util.*;
import java.io.*;

class DN {
    private String ma, ten;
    private int sl;
    public DN(String ma, String ten, int sl) {
        this.ma = ma;
        this.ten = ten;
        this.sl = sl;
    }
    public String getMa() {
        return ma;
    }
    @Override
    public String toString() {
        return ma + " " + ten + " " + sl;
    }
    
}

public class danhsachdoanhnghiep {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DN.in"));
        int n = sc.nextInt();
        DN[] a = new DN[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new DN(sc.nextLine(), sc.nextLine(), sc.nextInt());
        }
        Arrays.sort(a, (DN o1, DN o2) -> o1.getMa().compareTo(o2.getMa()));
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
