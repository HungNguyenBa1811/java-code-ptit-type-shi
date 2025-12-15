import java.util.*;

class NV {
    @SuppressWarnings("unused")
    private String id, ten, sohieu, chucvu, bacluong;
    public NV(String id, String ten) {
        this.id = id;
        this.ten = ten;
        this.chucvu = id.substring(0, 2);
        this.bacluong = id.substring(2, 4);
        this.sohieu = id.substring(4);
    }
    public String getSohieu() {
        return sohieu;
    }
    public String getBacluong() {
        return bacluong;
    }
    public String getTen() {
        return ten;
    }
    public String getChucvu() {
        return chucvu;
    }
    public void setChucvu(String chucvu) {
        this.chucvu = chucvu;
    }
    @Override
    public String toString() {
        return String.format("%s %s %s %s", ten, chucvu, sohieu, bacluong);
    }
}

public class timkiemnhanvientheoten {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<NV> a = new ArrayList<>();
        int max_gd = 1, max_tp = 3, max_pp = 3;
        while (n-- > 0) {
            NV x = new NV(sc.next(), sc.nextLine().trim());
            String res = x.getChucvu();
            if(res.equals("GD")) {
                if (Integer.parseInt(x.getSohieu()) > max_gd) x.setChucvu("NV");
            }
            if(res.equals("TP")) {
                if (Integer.parseInt(x.getSohieu()) > max_tp) x.setChucvu("NV");
            }
            if(res.equals("PP")) {
                if (Integer.parseInt(x.getSohieu()) > max_pp) x.setChucvu("NV");
            }
            a.add(x);
        }
        Collections.sort(a, (o1, o2) -> {
            if (o1.getBacluong().equals(o2.getBacluong()))
                return o1.getSohieu().compareTo(o2.getSohieu());
            return -o1.getBacluong().compareTo(o2.getBacluong());
        });
        int q = sc.nextInt();
        sc.nextLine();
        while (q-- > 0) {
            String s = sc.nextLine();
            for (NV x : a) {
                if (x.getTen().toLowerCase().contains(s.toLowerCase()))
                    System.out.println(x);
            }
            System.out.println();
        }
        sc.close();
    }
    // Biden
}
