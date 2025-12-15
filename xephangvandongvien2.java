import java.util.*;

class VDV {
    private String id, name, dob, startTime, endTime, thucte, uutien, tong;
    private int rank;
    private static int i = 1;
    public VDV(String name, String dob, String startTime, String endTime) {
        this.id = String.format("VDV%02d", i++);
        this.name = name;
        this.dob = dob;
        this.startTime = startTime;
        this.endTime = endTime;
        resolver();
    }
    public String getId() {
        return id;
    }
    public String getTong() {
        return tong;
    }
    public int getRank() {
        return rank;
    }
    public void setRank(int rank) {
        this.rank = rank;
    }
    private int stringToSec(String s) {
        String[] w = s.split(":");
        return Integer.parseInt(w[0]) * 3600 + Integer.parseInt(w[1]) * 60 + Integer.parseInt(w[2]);
    }
    private String secToString(int x) {
        int h = x / 3600;
        x %= 3600;
        int m = x / 60;
        x %= 60;
        int s = x;
        return String.format("%02d:%02d:%02d", h, m, s);
    }
    private int calcBonus(int x) {
        if (x >= 32) return 3;
        if (x >= 25) return 2;
        if (x >= 18) return 1;
        return 0;
    }
    private void resolver() {
        int st = stringToSec(startTime);
        int en = stringToSec(endTime);
        this.thucte = secToString(en - st);
        int age = 2021 - Integer.parseInt(dob.substring(dob.length() - 4));
        this.uutien = secToString(calcBonus(age));
        this.tong = secToString(en - st - calcBonus(age));
    }
    @Override
    public String toString() {
        return id + " " + name + " " + thucte + " " + uutien + " " + tong + " " + rank;
    }
    
}

public class xephangvandongvien2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        VDV[] a = new VDV[n];
        for (int i = 0; i < n; i++) {
            a[i] = new VDV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
        }
        VDV[] b = a.clone();
        Arrays.sort(b, (VDV o1, VDV o2) -> {
            return o1.getTong().compareTo(o2.getTong());
        });
        for (int i = 0; i < n; i++) {
            if (i > 0 && b[i].getTong().equals(b[i - 1].getTong()))
                b[i].setRank(b[i - 1].getRank());
            else
                b[i].setRank(i + 1);
        }
        Arrays.sort(b, (VDV o1, VDV o2) -> {
            if (o1.getRank() == o2.getRank()) 
                return o1.getId().compareTo(o2.getId());
            return Integer.compare(o1.getRank(), o2.getRank());
        });
        for (int i = 0; i < n; i++)
            System.out.println(b[i]);
        sc.close();
    }
    // Biden
}
