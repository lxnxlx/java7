package ru.urfu.student.shapes.model;

public class Rectangle extends Shape {
    private final double width;
    private final double height;

    public Rectangle(double width, double height, Point position, FillStyle fillStyle) {
        super(position, fillStyle);
        requirePositive(width, "Размер по ширине");
        requirePositive(height, "Размер по высоте");
        if (!Double.isFinite(width * height)) {
            throw new IllegalArgumentException("Площадь прямоугольника слишком велика.");
        }
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public String getName() {
        return "Прямоугольник";
    }
}

