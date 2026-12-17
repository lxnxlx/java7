package ru.urfu.student.shapes.service;

import java.util.ArrayList;
import java.util.Collections;
import ru.urfu.student.shapes.exception.DrawingFullException;
import ru.urfu.student.shapes.exception.EmptyDrawingException;
import ru.urfu.student.shapes.model.Shape;

public class Drawing {
    private final ArrayList<Shape> shapes = new ArrayList<>();
    private final int limit;

    public Drawing(int limit) {
        this.limit = limit;
    }

    public void add(Shape shape) {
        if (shapes.size() >= limit) {
            throw new DrawingFullException("Достигнут лимит фигур: " + limit);
        }
        shapes.add(shape);
    }

    public Shape get(int index) {
        return shapes.get(index);
    }

    public void printPlan() throws EmptyDrawingException {
        if (shapes.isEmpty()) {
            throw new EmptyDrawingException("На рисунке пока нет фигур.");
        }
        Collections.sort(shapes);
        for (Shape shape : shapes) {
            System.out.printf("%s: %.2f%n", shape, shape.getArea());
            System.out.println(shape.getPosition());
            System.out.println(shape.getStyle().instruction());
        }
    }
}
