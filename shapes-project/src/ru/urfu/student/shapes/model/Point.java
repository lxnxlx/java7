package ru.urfu.student.shapes.model;

// Координаты после создания точки не меняются.
public record Point(int x, int y) implements Comparable<Point> {
    @Override
    public int compareTo(Point other) {
        if (x != other.x) {
            return Integer.compare(x, other.x);
        }
        return Integer.compare(y, other.y);
    }
}
