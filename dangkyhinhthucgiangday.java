import java.util.*;
import java.io.*;

class MH {
    private String ma, ten, htlithuyet, htthuchanh;
    private int sotinchi;
    public MH(String ma, String ten, int sotinchi, String htlithuyet, String htthuchanh) {
        this.ma = ma;
        this.ten = ten;
        this.sotinchi = sotinchi;
        this.htlithuyet = htlithuyet;
        this.htthuchanh = htthuchanh;
    }
    public String getMa() {
        return ma;
    }
    public String getHtthuchanh() {
        return htthuchanh;
    }
    @Override
    public String toString() {
        return ma + " " + ten + " " + sotinchi + " " + htlithuyet + " " + htthuchanh;
    }
    
}

public class dangkyhinhthucgiangday {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("MONHOC.in"));
        int n = sc.nextInt();
        sc.nextLine();
        ArrayList<MH> a = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            String ma = sc.nextLine();
            String ten = sc.nextLine();
            int tc = sc.nextInt();
            sc.nextLine();
            String lt = sc.nextLine();
            String th = sc.nextLine();
            a.add(new MH(ma, ten, tc, lt, th));
        }
        Collections.sort(a, (o1, o2) -> {
            return o1.getMa().compareTo(o2.getMa());
        });
        for (MH x : a) 
            if(x.getHtthuchanh().contains(".ptit.edu.vn") || x.getHtthuchanh().equals("Truc tuyen")) 
                System.out.println(x);
        sc.close();
    }
    // Biden
}
