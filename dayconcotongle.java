import java.util.*;

public class dayconcotongle {
    static boolean check(int x) {
        return x % 2 != 0;
    }

    static List<Integer> v = new ArrayList<>();
    static List<List<Integer>> res = new ArrayList<>();
    static int[] a = new int[20];
    static int n, sum = 0;

    static void Try(int pos) {
        for (int i = pos; i < n; i++) {
            sum += a[i];
            v.add(a[i]);
            if (check(sum)) {
                res.add(new ArrayList<>(v));
            }
            if (i + 1 < n) {
                Try(i + 1);
            }
            v.remove(v.size() - 1);
            sum -= a[i];
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            n = sc.nextInt();
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            Integer[] temp = new Integer[n];
            for (int i = 0; i < n; i++) {
                temp[i] = a[i];
            }
            Arrays.sort(temp, Collections.reverseOrder());
            for (int i = 0; i < n; i++) {
                a[i] = temp[i];
            }
            Try(0);
            Collections.sort(res, (list1, list2) -> {
                int minLen = Math.min(list1.size(), list2.size());
                for (int i = 0; i < minLen; i++) {
                    if (!list1.get(i).equals(list2.get(i))) {
                        return list1.get(i) - list2.get(i);
                    }
                }
                return list1.size() - list2.size();
            });
            for (List<Integer> x : res) {
                for (int y : x) {
                    System.out.print(y + " ");
                }
                System.out.println();
            }
            res.clear();
        }
        sc.close();
    }
    // Biden
}