import java.util.*;

class Point {
    private double x, y;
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
    public double circle_area(Point p1, Point p2) {
        double a = distance(p1);
        double b = distance(p2);
        double c = distance(p1, p2);
        double s = Math.sqrt((a + b + c) * (a + b - c) * (a - b + c) * (-a + b + c));
        double r = a * b * c / s;
        return Math.PI * r * r;
    }
    @Override
    public String toString() {
        return super.toString();
    }
}

public class dientichhinhtronngoaitieptamgiac {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            Point a = new Point(sc.nextDouble(), sc.nextDouble());
            Point b = new Point(sc.nextDouble(), sc.nextDouble());
            Point c = new Point(sc.nextDouble(), sc.nextDouble());
            double AB = a.distance(b);
            double BC = b.distance(c);
            double AC = a.distance(c);
            if (AB + BC > AC && AB + AC > BC && BC + AC > AB)
                System.out.printf("%.3f%n", a.circle_area(b, c));
            else
                System.out.println("INVALID");
        }
        sc.close();
    }
    // Biden
}
