package ru.urfu.student.shapes.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Objects;
import ru.urfu.student.shapes.exception.DrawingFullException;
import ru.urfu.student.shapes.exception.EmptyDrawingException;
import ru.urfu.student.shapes.model.Point;
import ru.urfu.student.shapes.model.Shape;

public class Drawing {
    private final List<Shape> shapes = new ArrayList<>();
    private final int capacity;

    public Drawing(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Лимит фигур должен быть положительным.");
        }
        this.capacity = capacity;
    }

    public void add(Shape shape) {
        Objects.requireNonNull(shape, "Нельзя добавить отсутствующую фигуру.");
        if (shapes.size() >= capacity) {
            throw new DrawingFullException(
                    "Нельзя добавить фигуру: достигнут лимит " + capacity + ".");
        }
        shapes.add(shape);
    }

    // Если в одной позиции несколько фигур, удаляется первая добавленная.
    public Shape removeAt(Point position) {
        Objects.requireNonNull(position, "Укажите позицию для удаления.");
        for (int i = 0; i < shapes.size(); i++) {
            if (shapes.get(i).getPosition().equals(position)) {
                return shapes.remove(i);
            }
        }
        throw new NoSuchElementException(
                "В позиции (" + position.x() + ", " + position.y() + ") нет фигуры.");
    }

    public void printDrawingPlan() throws EmptyDrawingException {
        if (shapes.isEmpty()) {
            throw new EmptyDrawingException(
                    "Нельзя составить план рисования: рисунок пуст. Добавьте фигуры.");
        }

        List<Shape> sortedShapes = new ArrayList<>(shapes);
        Collections.sort(sortedShapes);
        System.out.println("План рисования по возрастанию площади:");
        for (Shape shape : sortedShapes) {
            Point position = shape.getPosition();
            System.out.printf(Locale.US,
                    "%s: площадь %.2f; позиция (%d, %d); заливка: %s%n",
                    shape.getName(), shape.area(), position.x(), position.y(),
                    shape.getFillStyle().getDisplayName());
            System.out.println("  " + shape.getFillStyle().drawingInstruction());
        }
    }

    public void printSortedPositions() {
        List<Point> positions = new ArrayList<>();
        for (Shape shape : shapes) {
            positions.add(shape.getPosition());
        }
        Collections.sort(positions);
        System.out.println("Позиции фигур по x, затем по y:");
        for (Point point : positions) {
            System.out.printf("(%d, %d)%n", point.x(), point.y());
        }
    }
}

