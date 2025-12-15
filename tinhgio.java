import java.util.*;

class Game {
    private String id, name, in, out;
    private int min_in, min_out;
    public Game(String id, String name, String in, String out) {
        this.id = id;
        this.name = name;
        this.in = in;
        this.out = out;
        this.min_in = timeToMin(in);
        this.min_out = timeToMin(out);
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getIn() {
        return in;
    }
    public void setIn(String in) {
        this.in = in;
    }
    public String getOut() {
        return out;
    }
    public void setOut(String out) {
        this.out = out;
    }
    public int getMin_in() {
        return min_in;
    }
    public void setMin_in(int min_in) {
        this.min_in = min_in;
    }
    public int getMin_out() {
        return min_out;
    }
    public void setMin_out(int min_out) {
        this.min_out = min_out;
    }
    public int timeToMin(String s) {
        String w[] = s.trim().split(":");
        return Integer.parseInt(w[0]) * 60 + Integer.parseInt(w[1]);
    }
    public String minToTime(int n) {
        int h = (Integer) n / 60;
        int m = n % 60;
        return String.format("%d gio %d phut", h, m);
    }
    @Override
    public String toString() {
        return String.format("%s %s %s", id, name, minToTime(min_out - min_in));
    }

}

public class tinhgio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        Game[] a = new Game[n];
        for(int i = 0; i < n; i++) 
            a[i] = new Game(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
        Arrays.sort(a, (Game o1, Game o2) -> -Integer.compare(o1.getMin_out() - o1.getMin_in(), o2.getMin_out() - o2.getMin_in()));
        for(int i = 0; i < n; i++) 
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
