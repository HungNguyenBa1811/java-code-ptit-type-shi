import java.util.*;
import java.io.*;

class LoaiPhong implements Comparable<LoaiPhong> {
    private String ma, ten;
    private int dongia;
    private double phiphucvu;
    public LoaiPhong(String s) {
        resolver(s);
    }
    private void resolver(String s) {
        String[] w = s.trim().split("\\s+");
        this.ma = w[0];
        this.ten = w[1];
        this.dongia = Integer.parseInt(w[2]);
        this.phiphucvu = Double.parseDouble(w[3]);
    }
    public String getTen() {
        return ten;
    }
    @Override
    public String toString() {
        return ma + " " + ten + " " + dongia + " " + String.format("%.2f", phiphucvu);
    }
    @Override 
    public int compareTo(LoaiPhong o) {
        return ten.compareTo(o.getTen());
    }
}

public class loaiphong {
    public static void main(String[] args) throws IOException {
        ArrayList<LoaiPhong> ds = new ArrayList<>();
        Scanner in = new Scanner(new File("PHONG.in"));
        int n = Integer.parseInt(in.nextLine());
        while(n-->0){
            ds.add(new LoaiPhong(in.nextLine()));
        }
        Collections.sort(ds);
        for(LoaiPhong tmp : ds){
            System.out.println(tmp);
        }
        in.close();
    }
    // Biden
}