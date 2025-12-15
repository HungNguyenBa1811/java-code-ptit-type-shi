import java.util.*;

class NV {
    private String id, ten, sohieu, chucvu, bacluong;
    private static int max_gd = 1, max_tp = 3, max_pp = 3;
    private static int gd_cnt = 0, tp_cnt = 0, pp_cnt = 0;
    public NV(String id, String ten) {
        this.id = id;
        this.ten = ten;
        this.chucvu = calcChucvu();
        this.bacluong = id.substring(2, 4);
        this.sohieu = id.substring(4, 7);
    }
    private String calcChucvu() {
        String res = id.substring(0, 2);
        if(res.equals("GD") && gd_cnt < max_gd) {
            gd_cnt++;
            return "GD";
        }
        if(res.equals("TP") && tp_cnt < max_tp) {
            tp_cnt++;
            return "TP";
        }
        if(res.equals("PP") && pp_cnt < max_pp) {
            pp_cnt++;
            return "PP";
        }
        return "NV";
    }
    public String getSohieu() {
        return sohieu;
    }
    public String getBacluong() {
        return bacluong;
    }
    public String getChucvu() {
        return chucvu;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %s", ten, chucvu, sohieu, bacluong);
    }
}

public class lietkenhanvientheonhom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<NV> a = new ArrayList<>();
        while (n-- > 0) {
            a.add(new NV(sc.next(), sc.nextLine().trim()));
        }
        Collections.sort(a, (o1, o2) -> {
            if (o1.getBacluong().equals(o2.getBacluong()))
                return o1.getSohieu().compareTo(o2.getSohieu());
            return -o1.getBacluong().compareTo(o2.getBacluong());
        });
        int q = sc.nextInt();
        while (q-- > 0) {
            String s = sc.next();
            for (NV x : a) {
                if (x.getChucvu().equals(s))
                    System.out.println(x);
            }
            System.out.println();
        }
        sc.close();
    }
    // Biden
}
