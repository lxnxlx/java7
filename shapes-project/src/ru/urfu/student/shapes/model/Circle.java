package ru.urfu.student.shapes.model;

public class Circle extends Shape {
    private final double radius;

    public Circle(double radius, Point position, FillStyle fillStyle) {
        super(position, fillStyle);
        requirePositive(radius, "Радиус");
        if (!Double.isFinite(Math.PI * radius * radius)) {
            throw new IllegalArgumentException("Площадь круга слишком велика.");
        }
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public String getName() {
        return "Круг";
    }
}

