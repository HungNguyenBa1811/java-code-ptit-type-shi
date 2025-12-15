import java.util.*;

class Point {
    private double x;
    private double y;

    public Point() {
    }

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Point(Point p) {
        this.x = p.getX();
        this.y = p.getY();
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    // public void setX(double x) {
    // this.x = x;
    // }
    // public void setY(double y) {
    // this.y = y;
    // }
    public double distance(Point p) {
        return Math.sqrt((this.x - p.getX()) * (this.x - p.getX()) + (this.y - p.getY()) * (this.y - p.getY()));
    }

    public double distance(Point p1, Point p2) {
        return Math.sqrt((p1.getX() - p2.getX()) * (p1.getX() - p2.getX()) + (p1.getY() - p2.getY()) * (p1.getY() - p2.getY()));
    }

    public double area(Point b, Point c) {
        return 0.5 * Math.abs((b.getX() - this.x) * (c.getY() - this.y) - (c.getX() - this.x) * (b.getY() - this.y));
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

public class dientichdagiac {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int n = sc.nextInt();
            Point[] a = new Point[n];
            for (int i = 0; i < n; i++) {
                a[i] = new Point(sc.nextInt(), sc.nextInt());
            }
            double ans = 0;
            for (int i = 2; i < n; i++) {
                ans += a[0].area(a[i - 1], a[i]);
            }
            System.out.printf("%.3f%n", ans);
        }
        sc.close();
    }
    // Biden
}