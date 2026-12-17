package ru.urfu.student.shapes.model;

public class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height, Point position, FillStyle style) {
        super(position, style);
        checkSize(width);
        checkSize(height);
        this.width = width;
        this.height = height;
    }

    // У каждой фигуры своя формула площади.
    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public String toString() {
        return "Прямоугольник";
    }
}
