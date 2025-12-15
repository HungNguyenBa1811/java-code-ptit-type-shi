import java.util.*;

public class xoayvongkytu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] a = new String[n];
        for(int i = 0; i < n; i++)
            a[i] = sc.next();
        int res = Integer.MAX_VALUE;
        boolean check = true;
        Loop:
        for (int i = 0; i < n; i++) {
            String[] tmp = a.clone();
            int cnt = 0;
            for(int j = 0; j < n; j++) {
                int tmp_cnt = 0;
                while (!tmp[j].equals(a[i])) {
                    tmp[j] += tmp[j].charAt(0);
                    tmp[j] = tmp[j].substring(1);
                    cnt++; tmp_cnt++;
                    if (tmp_cnt > a[i].length()) {
                        check = false;
                        break Loop;
                    }
                }
            }
            res = Math.min(res, cnt);
        }
        System.out.print((check) ? res : -1);
        sc.close();
    }
}
