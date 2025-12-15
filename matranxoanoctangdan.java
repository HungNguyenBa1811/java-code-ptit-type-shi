import java.util.*;

public class matranxoanoctangdan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] a = new int[n][n];
        List<Integer> b = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
                b.add(a[i][j]);
            }
        }
        Collections.sort(b);
        int k = 0;
        int col_start = 0, col_end = n - 1, row_start = 0, row_end = n - 1;
        while(k < n * n){
            for(int i = col_start; i <= col_end; i++){
                a[row_start][i] = b.get(k);
                k++;
            }
            for(int i = row_start + 1; i <= row_end; i++){
                a[i][col_end] = b.get(k);
                k++;
            }
            for(int i = col_end - 1; i >= col_start; i--){
                a[row_end][i] = b.get(k);
                k++;
            }
            for(int i = row_end - 1; i > row_start; i--){
                a[i][col_start] = b.get(k);
                k++;
            }
            col_start++;
            row_start++;
            col_end--;
            row_end--;
        }
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
    // Biden
}