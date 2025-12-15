import java.util.*;

class Profile {
    private String name, dob;
    public Profile(String name, String dob) {
        this.name = name;
        this.dob = toymd(dob);
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDob() {
        return dob;
    }
    public void setDob(String dob) {
        this.dob = dob;
    }
    public String toymd(String s) {
        return s.substring(6, 10) + "/" + s.substring(3,5) + "/" + s.substring(0, 2);
    }
    @Override
    public String toString() {
        return name;
    }
}

public class trenhatgianhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Profile[] a = new Profile[n];
        for (int i = 0; i < n; i++)
            a[i] = new Profile(sc.next(), sc.next());
        Arrays.sort(a, (Profile o1, Profile o2) -> {
            return o1.getDob().compareTo(o2.getDob());
        });
        System.out.println(a[n - 1]);
        System.out.println(a[0]);
        sc.close();
    }
    // Biden
}
