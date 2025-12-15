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
    public void setX(double x) {
        this.x = x;
    }
    public void setY(double y) {
        this.y = y;
    }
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

public class chuvitamgiac {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            Point[] a = new Point[3];
            for (int i = 0; i < 3; i++) {
                a[i] = new Point(sc.nextDouble(), sc.nextDouble());
            }
            double AB = a[0].distance(a[1]);
            double BC = a[1].distance(a[2]);
            double AC = a[0].distance(a[2]);
            if (AB + BC > AC && AB + AC > BC && AC + BC > AB) System.out.printf("%.3f%n", AB + BC + AC);
            else System.out.println("INVALID");
        }
        sc.close();
    }
    // Biden
}
