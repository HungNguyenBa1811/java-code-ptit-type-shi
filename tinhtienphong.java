import java.util.*;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

class TP {
    private String ma, ten, sophong, ngaynhan, ngaytra;
    private int tiendv, songayo, ttien;
    private static int i = 1;
    public TP(String ten, String sophong, String ngaynhan, String ngaytra, int tiendv) {
        this.ma = String.format("KH%02d", i++);
        this.ten = sunsun50(ten);
        this.ngaynhan = sunsun40(ngaynhan);
        this.ngaytra = sunsun40(ngaytra);
        this.sophong = sophong;
        this.tiendv = tiendv;
        this.songayo = calcSongayo();
        this.ttien = calcTtien();
    }
    private String sunsun50(String name) {
        String res = new String();
        String[] w = name.trim().toLowerCase().split("\\s+");
        for (int i = 0; i < w.length; i++) {
            res += w[i].substring(0, 1).toUpperCase() + w[i].substring(1) + " ";
        }
        return res.trim();
    }
    private String sunsun40(String date) {
        StringBuilder res = new StringBuilder(date);
        if (res.charAt(1) == '/')
            res.insert(0, '0');
        if (res.charAt(4) == '/')
            res.insert(3, '0');
        return res.toString();
    }
    private int calcSongayo() {
        DateTimeFormatter fo = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate st = LocalDate.parse(ngaynhan, fo);
        LocalDate en = LocalDate.parse(ngaytra, fo);
        return (int) ChronoUnit.DAYS.between(st, en) + 1;
    }
    private int calcTtien() {
        int tang = Integer.parseInt(sophong.substring(0, 1));
        int res = tiendv;
        if (tang == 1) return res + songayo * 25;
        if (tang == 2) return res + songayo * 34;
        if (tang == 3) return res + songayo * 50;
        return res + songayo * 80;
    }
    public int getTtien() {
        return ttien;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %d %d", ma, ten, sophong, songayo, ttien);
    }
    
}

public class tinhtienphong {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        int n = sc.nextInt();
        TP[] a = new TP[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            a[i] = new TP(sc.nextLine(), sc.next(), sc.next(), sc.next(), sc.nextInt());
        }
        Arrays.sort(a, (TP o1, TP o2) -> -Integer.compare(o1.getTtien(), o2.getTtien()));
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
