import java.util.*;
import java.io.*;

class Pair <F extends Number, S extends Number> {
    private F first;
    private S second;
    public Pair(F first, S second) {
        this.first = first;
        this.second = second;
    }
    public F getFirst() {
        return first;
    }
    public void setFirst(F first) {
        this.first = first;
    }
    public S getSecond() {
        return second;
    }
    public void setSecond(S second) {
        this.second = second;
    }
    private boolean nt(int x) {
        for (int i = 2; i * i <= x; ++i)
            if (x % i == 0) return false;
        return true;
    }
    public boolean isPrime() {
        return nt((Integer) first) && nt((Integer) second); 
    }
    @Override
    public String toString() {
        return String.format("%s %s", first, second);
    }
    
}

public class loppair_generic_ {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("DATA.in"));
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            boolean check = false;
            for(int i = 2; i <= 2*Math.sqrt(n); i++){
                Pair<Integer, Integer> p = new Pair<>(i, n-i);
                if(p.isPrime()){
                    System.out.println(p);
                    check = true;
                    break; 
                }
            }
            if(!check) System.out.println(-1);
        }
        sc.close();
    }
    // Biden
}
