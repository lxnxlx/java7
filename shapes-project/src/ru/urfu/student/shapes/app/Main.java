package ru.urfu.student.shapes.app;

import ru.urfu.student.shapes.exception.DrawingFullException;
import ru.urfu.student.shapes.exception.EmptyDrawingException;
import ru.urfu.student.shapes.model.Circle;
import ru.urfu.student.shapes.model.FillStyle;
import ru.urfu.student.shapes.model.Point;
import ru.urfu.student.shapes.model.Rectangle;
import ru.urfu.student.shapes.service.Drawing;

public class Main {
    public static void main(String[] args) {
        Drawing drawing = new Drawing(2);
        Point point = new Point(1, 3);

        // Показываем проверяемое исключение до добавления фигур.
        show(drawing);
        drawing.add(new Rectangle(5, 4, new Point(4, 1), FillStyle.OUTLINE));
        drawing.add(new Circle(2, point, FillStyle.SOLID));
        show(drawing);

        // Каждая ошибка обрабатывается отдельно, чтобы показать все случаи.
        try {
            new Circle(-1, point, FillStyle.SOLID);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println(drawing.get(2));
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Третьей фигуры нет.");
        }

        try {
            drawing.add(new Circle(1, point, FillStyle.OUTLINE));
        } catch (DrawingFullException e) {
            System.out.println(e.getMessage());
        }
    }

    static void show(Drawing drawing) {
        try {
            drawing.printPlan();
        } catch (EmptyDrawingException e) {
            System.out.println(e.getMessage());
        }
    }
}
