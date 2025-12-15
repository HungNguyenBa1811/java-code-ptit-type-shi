import java.util.Scanner;

public class hinhvuong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x1_1 = sc.nextInt();
        int y1_1 = sc.nextInt();
        int x2_1 = sc.nextInt();
        int y2_1 = sc.nextInt();
        int x1_2 = sc.nextInt();
        int y1_2 = sc.nextInt();
        int x2_2 = sc.nextInt();
        int y2_2 = sc.nextInt();

        int minX = Math.min(Math.min(x1_1, x2_1), Math.min(x1_2, x2_2));
        int maxX = Math.max(Math.max(x1_1, x2_1), Math.max(x1_2, x2_2));
        int minY = Math.min(Math.min(y1_1, y2_1), Math.min(y1_2, y2_2));
        int maxY = Math.max(Math.max(y1_1, y2_1), Math.max(y1_2, y2_2));

        int dx = maxX - minX;
        int dy = maxY - minY;
        System.out.println((dx > dy) ? dx * dx : dy * dy);
        sc.close();
    }
    // Biden
}
