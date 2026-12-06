package ru.urfu.student.shapes.model;

// Запись неизменяема и может реализовывать интерфейсы.
public record Point(int x, int y) implements Comparable<Point> {
    @Override
    public int compareTo(Point other) {
        int byX = Integer.compare(x, other.x);
        return byX != 0 ? byX : Integer.compare(y, other.y);
    }
}

