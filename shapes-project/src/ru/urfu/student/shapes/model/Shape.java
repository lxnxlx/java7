package ru.urfu.student.shapes.model;

import java.util.Objects;

public abstract class Shape implements Comparable<Shape> {
    private final Point position;
    private final FillStyle fillStyle;

    protected Shape(Point position, FillStyle fillStyle) {
        this.position = Objects.requireNonNull(position, "Позиция фигуры обязательна.");
        this.fillStyle = Objects.requireNonNull(fillStyle, "Стиль заливки обязателен.");
    }

    protected static void requirePositive(double value, String name) {
        if (!Double.isFinite(value) || value <= 0) {
            throw new IllegalArgumentException(
                    name + " должен быть положительным конечным числом.");
        }
    }

    public Point getPosition() {
        return position;
    }

    public FillStyle getFillStyle() {
        return fillStyle;
    }

    public abstract double area();

    public abstract String getName();

    @Override
    public int compareTo(Shape other) {
        return Double.compare(area(), other.area());
    }
}

