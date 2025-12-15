import java.util.*;
import java.io.*;

class Person {
    private String tendaydu, ho, ten, tat;
    public Person(String tendaydu) {
        this.tendaydu = tendaydu;
        resolver();
    }
    private void resolver() {
        String[] w = tendaydu.split("\\s+");
        this.ho = w[0];
        this.ten = w[w.length - 1];
        this.tat = "" + w[0].toUpperCase().charAt(0);
        for (int i = 1; i < w.length; i++)  
            this.tat += "." + w[i].toUpperCase().charAt(0);
    }
    public String getHo() {
        return ho;
    }
    public String getTen() {
        return ten;
    }
    public String getTendaydu() {
        return tendaydu;
    }
    public String getTat() {
        return tat;
    }
    
}


public class tenviettat {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DANHSACH.in"));
        int n = sc.nextInt();
        sc.nextLine();
        ArrayList<Person> a = new ArrayList<>();
        while (n-- > 0) {
            a.add(new Person(sc.nextLine()));
        }
        Collections.sort(a, (o1, o2) -> {
            if (o1.getTen().equals(o2.getTen()))
                return o1.getHo().compareTo(o2.getHo());
            return o1.getTen().compareTo(o2.getTen());
        });
        int q = sc.nextInt();
        sc.nextLine();
        while (q-- > 0) {
            String s = sc.nextLine();
            int pos = -1;
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == '*') {
                    pos = i;
                    break;
                }
            }
            for (Person x : a) {
                if (s.substring(0, pos).equals(x.getTat().substring(0, pos)) && s.substring(pos + 1).equals(x.getTat().substring(pos + 1)))
                    System.out.println(x.getTendaydu());
            }
        }
        sc.close();
    }
    // Biden
}

// follow page + đăng kí (điền form) + phát tờ checklist, quét qr
// mang lap