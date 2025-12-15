import java.io.File;
import java.util.*;

class MH {
    private String id, name;
    public MH(String id, String name) {
        this.id = id;
        this.name = name;
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
}

class GV {
    private String id, name;
    private double hour;
    private List<TG> history;
    public GV(String id, String name) {
        this.id = id;
        this.name = name;
        this.hour = 0;
        this.history = new ArrayList<>();
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getHour() {
        return hour;
    }
    public void addTG(TG tg) {
        this.hour += tg.getTime();
        history.add(tg);
    }
    public List<TG> getHistory() {
        return history;
    }
    public void setHour(double hour) {
        this.hour += hour;
    }
    @Override
    public String toString() {
        return String.format("%s %.2f", name, hour);
    }
    
}

class TG {
    private String gvId, mhId, mh;
    private double time;
    public TG(String gvId, String mhId, double time) {
        this.gvId = gvId;
        this.mhId = mhId;
        this.time = time;
    }
    public String getGvId() {
        return gvId;
    }
    public String getMhId() {
        return mhId;
    }
    public double getTime() {
        return time;
    }
    public String getMh() {
        return mh;
    }
    public void setMh(String mh) {
        this.mh = mh;
    }
    @Override
    public String toString() {
        return mh + " " + time;
    }
}

public class tinhgiochuan {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("MONHOC.in"));
        Scanner sd = new Scanner(new File("GIANGVIEN.in"));
        Scanner se = new Scanner(new File("GIOCHUAN.in"));
        int n = sc.nextInt();
        MH[] a = new MH[n];
        for (int i = 0; i < n; i++)
            a[i] = new MH(sc.next(), sc.nextLine());
        int m = sd.nextInt();
        GV[] b = new GV[m];
        for (int i = 0; i < m; i++)
            b[i] = new GV(sd.next(), sd.nextLine());
        int q = se.nextInt();
        TG[] c = new TG[q];
        for (int i = 0; i < q; i++)
            c[i] = new TG(se.next(), se.next(), se.nextDouble());
        for (int i = 0; i < q; i++)
            for (int j = 0; j < n; j++)
                if (a[j].getId().equals(c[i].getMhId()))
                    c[i].setMh(a[j].getName());
        for (int i = 0; i < m; i++)
            for (int j = 0; j < q; j++)
                if (b[i].getId().equals(c[j].getGvId()))
                    b[i].addTG(c[j]);
        for (int i = 0; i < m; i++) 
            System.out.println(b[i]);
        sc.close();
        sd.close();
        se.close();
    }
    // Biden
}
