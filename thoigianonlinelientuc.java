import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.io.*;

class Online {
    private String ten, bd, kt;
    private int phut;
    public Online(String ten, String bd, String kt) {
        this.ten = ten;
        this.bd = bd;
        this.kt = kt;
        this.phut = calcPhut();
    }
    private int calcPhut(){
        DateTimeFormatter fo = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        LocalDateTime st = LocalDateTime.parse(bd, fo);
        LocalDateTime en = LocalDateTime.parse(kt, fo);
        return (int) Math.abs(ChronoUnit.MINUTES.between(st, en));
    }
    public String getTen() {
        return ten;
    }
    public int getPhut() {
        return phut;
    }
    @Override
    public String toString() {
        return  ten + " " + phut;
    }
}

public class thoigianonlinelientuc {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("ONLINE.in"));
        int n = sc.nextInt();
        sc.nextLine();
        Online[] a = new Online[n];
        for (int i = 0; i < n; i++) {
            a[i] = new Online(sc.nextLine(), sc.nextLine(), sc.nextLine());
        }
        Arrays.sort(a, (Online o1, Online o2) -> {
            if (o1.getPhut() == o2.getPhut())
                return o1.getTen().compareTo(o2.getTen());
            return -Integer.compare(o1.getPhut(), o2.getPhut());
        });
        for (int i = 0; i < n; i++)
            System.out.println(a[i]);
        sc.close();
    }
    // Biden
}
