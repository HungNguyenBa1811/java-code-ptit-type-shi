import java.util.*;
import java.io.*;

class SP {
    private String ma, ten;
    private int gia, bh;
    public SP(String ma, String ten, int gia, int bh) {
        this.ma = ma;
        this.ten = ten;
        this.gia = gia;
        this.bh = bh;
    }
    public String getMa() {
        return ma;
    }
    public int getGia() {
        return gia;
    }
    @Override
    public String toString() {
        return String.format("%s %s %d %d", ma, ten, gia, bh);
    }
    
}

public class danhsachsanpham2 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("SANPHAM.in"));
        int n = sc.nextInt();
        SP[] a = new SP[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new SP(sc.nextLine(), sc.nextLine(), sc.nextInt(), sc.nextInt());
        }
        Arrays.sort(a, (SP o1, SP o2) -> {
            if (o1.getGia() == o2.getGia())
                return o1.getMa().compareTo(o2.getMa());
            return -Integer.compare(o1.getGia(), o2.getGia());
        });
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
