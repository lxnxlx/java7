package ru.urfu.student.shapes.model;

public abstract class Shape implements Comparable<Shape> {
    private Point position;
    private FillStyle style;

    protected Shape(Point position, FillStyle style) {
        this.position = position;
        this.style = style;
    }

    public Point getPosition() {
        return position;
    }

    public FillStyle getStyle() {
        return style;
    }

    public abstract double getArea();

    // Меньшая площадь идёт раньше при сортировке.
    @Override
    public int compareTo(Shape other) {
        return Double.compare(getArea(), other.getArea());
    }

    protected static void checkSize(double size) {
        if (!Double.isFinite(size) || size <= 0) {
            throw new IllegalArgumentException("Размер должен быть положительным числом.");
        }
    }
}
