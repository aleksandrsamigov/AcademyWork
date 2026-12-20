import java.util.Objects;

public class Point {
    private static int createdCount;

    private final double x;
    private final double y;

    public Point() {
        this(0.0, 0.0);
    }

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
        createdCount++;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public static int getCreatedCount() {
        return createdCount;
    }

    public double distanceTo(Point other) {
        Objects.requireNonNull(other, "Другая точка не должна быть null");
        double dx = x - other.x;
        double dy = y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return "Point{x=" + x + ", y=" + y + '}';
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Point)) {
            return false;
        }
        Point point = (Point) object;
        return Double.compare(point.x, x) == 0 && Double.compare(point.y, y) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}