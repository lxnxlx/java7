package ru.urfu.student.shapes.model;

public class Circle extends Shape {
    private double radius;

    public Circle(double radius, Point position, FillStyle style) {
        super(position, style);
        checkSize(radius);
        this.radius = radius;
    }

    // У каждой фигуры своя формула площади.
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return "Круг";
    }
}
