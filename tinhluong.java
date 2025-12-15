import java.util.*;

class Luong {
    private String ma, ten, phongban;
    private long lcb, ngaycong, heso, luongthang;
    public Luong(String ma, String ten, long lcb, long ngaycong) {
        this.ma = ma;
        this.ten = ten;
        this.lcb = lcb;
        this.ngaycong = ngaycong;
        this.heso = calcHeso();
        this.luongthang = calcLuongthang();
    }
    public String getMa() {
        return ma;
    }
    public void setPhongban(String phongban) {
        this.phongban = phongban.trim();
    }
    private long calcHeso() {
        long[][] shitass = {
            {10, 12, 14, 20}, // A
            {10, 11, 13, 16}, // B
            {9, 10, 12, 14},  // C
            {8, 9, 11, 13}    // D
        };
        int years = Integer.parseInt(ma.substring(1, 3));
        int g = "ABCD".indexOf(ma.charAt(0));
        int c;
        if (years <= 3) c = 0;
        else if (years <= 8) c = 1;
        else if (years <= 15) c = 2;
        else c = 3;
        return shitass[g][c];
    }   
    private long calcLuongthang() {
        return lcb * ngaycong * heso * 1000;
    }
    @Override
    public String toString() {
        return ma + " " + ten + " " + phongban + " " + luongthang;
    }
}

public class tinhluong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        sc.nextLine();
        Map<String, String> mp = new HashMap<>();
        while (q-- > 0) {
            mp.put(sc.next(), sc.nextLine());
        }
        int n = sc.nextInt();
        Luong[] a = new Luong[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new Luong(sc.nextLine(), sc.nextLine(), sc.nextLong(), sc.nextLong());
            a[i].setPhongban(mp.get(a[i].getMa().substring(3, 5)));
        }
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
