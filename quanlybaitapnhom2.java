import java.util.*;

class SV {
    private String ma, ten, sdt;
    private int stt;
    public SV(String ma, String ten, String sdt, int stt) {
        this.ma = ma;
        this.ten = ten;
        this.sdt = sdt;
        this.stt = stt;
    }
    public String getMa() {
        return ma;
    }
    public int getStt() {
        return stt;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %d ", ma, ten, sdt, stt);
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
        return String.format("%s", ten);
    }
}

public class quanlybaitapnhom2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        ArrayList<SV> a = new ArrayList<>();
        Map<Integer, BTL> mp = new HashMap<>();
        while(n-- > 0) {
            sc.nextLine();
            a.add(new SV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextInt()));
        }
        sc.nextLine();
        for (int i = 1; i <= m; i++) 
            mp.put(i, new BTL(sc.nextLine()));
        Collections.sort(a, (o1, o2) -> o1.getMa().compareTo(o2.getMa()));
        for (SV x : a) {
            System.out.println(x.toString() + mp.get(x.getStt()));
        }
        sc.close();
    }
    // Biden
}
