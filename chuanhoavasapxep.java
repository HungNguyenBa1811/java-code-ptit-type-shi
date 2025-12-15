import java.util.*;
import java.io.*;

class Person {
    private String tendaydu, ho, ten, dem;
    public Person(String tendaydu) {
        this.tendaydu = sunsun50(tendaydu);
        resolver();
    }
    private String sunsun50(String name) {
        String res = new String();
        String[] w = name.trim().toLowerCase().split("\\s+");
        for (int i = 0; i < w.length; i++) {
            res += w[i].substring(0, 1).toUpperCase() + w[i].substring(1) + " ";
        }
        return res.trim();
    }
    private void resolver() {
        String[] w = tendaydu.split("\\s+");
        this.ten = w[w.length - 1];
        this.ho = w[0];
        this.dem = "";
        for (int i = 1; i < w.length - 1; i++)  
            this.dem += w[i] + " ";
    }
    public String getHo() {
        return ho;
    }
    public String getTen() {
        return ten;
    }
    public String getDem() {
        return dem;
    }
    public String getTendaydu() {
        return tendaydu;
    }
}

public class chuanhoavasapxep {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DANHSACH.in"));
        ArrayList<Person> a = new ArrayList<>();
        while (sc.hasNextLine()) {
            String s = sc.nextLine().toLowerCase();
            a.add(new Person(s));
        }
        Collections.sort(a, (o1, o2) -> {
            if (o1.getTen().equals(o2.getTen())){
                if (o1.getHo().equals(o2.getHo()))
                    return o1.getDem().compareTo(o2.getDem());
                return o1.getHo().compareTo(o2.getHo());
            }
            return o1.getTen().compareTo(o2.getTen());
        });
        for (Person x : a)
            System.out.println(x.getTendaydu());
        sc.close();
    }
    // Biden
}