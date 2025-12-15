import java.util.*;

class Matrix {
    private int n, m;
    private int[][] a;
    public Matrix(int n, int m) {
        this.n = n;
        this.m = m;
        this.a = new int[n][m];
    }
    public int getN() {
        return n;
    }
    public void setN(int n) {
        this.n = n;
    }
    public int getM() {
        return m;
    }
    public void setM(int m) {
        this.m = m;
    }
    public int[][] getA() {
        return a;
    }
    public void setA(int[][] a) {
        this.a = a;
    }
    public void setIndex(int i, int j, int value) {
        this.a[i][j] = value;
    }
    public void nextMatrix(Scanner sc) {
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                a[i][j] = sc.nextInt();
            }
        }
    }
    public Matrix mul(Matrix o) {
        Matrix res = new Matrix(n, o.getM());
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < o.getM(); j++) {
                int ans = 0;
                for (int k = 0; k < m; k++){
                    ans += a[i][k] * o.getA()[k][j];
                }
                res.setIndex(i, j, ans);
            }
        }
        return res;
    }
    public Matrix trans() {
        Matrix res = new Matrix(m, n);
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                res.setIndex(i, j, a[j][i]);
            }
        }
        return res;
    }
    @Override
    public String toString() {
        String res = new String();
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                res += a[i][j] + " ";
            }
            res += "\n";
        }
        return res;
    }
}

public class tichmatranvachuyenvicuano {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt(), m = sc.nextInt();
            Matrix a = new Matrix(n,m);
            a.nextMatrix(sc);
            Matrix b = a.trans();
            System.out.println(a.mul(b));
        }
    }
    // Biden    
}
