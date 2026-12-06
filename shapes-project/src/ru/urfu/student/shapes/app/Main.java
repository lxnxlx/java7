package ru.urfu.student.shapes.app;

import java.util.NoSuchElementException;
import ru.urfu.student.shapes.exception.DrawingFullException;
import ru.urfu.student.shapes.exception.EmptyDrawingException;
import ru.urfu.student.shapes.model.Circle;
import ru.urfu.student.shapes.model.FillStyle;
import ru.urfu.student.shapes.model.Point;
import ru.urfu.student.shapes.model.Rectangle;
import ru.urfu.student.shapes.service.Drawing;

public class Main {
    public static void main(String[] args) {
        runNormalScenario();
        runExceptionScenarios();
    }

    private static void runNormalScenario() {
        System.out.println("=== Обычный запуск ===");
        Drawing drawing = new Drawing(3);
        drawing.add(new Rectangle(5, 4, new Point(4, 1), FillStyle.OUTLINE));
        drawing.add(new Circle(2, new Point(1, 3), FillStyle.SOLID));
        drawing.add(new Rectangle(3, 4, new Point(1, 1), FillStyle.HATCHED));
        try {
            drawing.printDrawingPlan();
        } catch (EmptyDrawingException e) {
            System.out.println("Ошибка плана: " + e.getMessage());
        }
        drawing.printSortedPositions();
    }

    private static void runExceptionScenarios() {
        System.out.println("\n=== Обработка исключений ===");

        // Стандартное исключение: недопустимый размер фигуры.
        try {
            new Circle(-2, new Point(0, 0), FillStyle.SOLID);
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }

        // Стандартное исключение: удаляемая фигура не найдена.
        Drawing drawing = new Drawing(1);
        drawing.add(new Circle(1, new Point(0, 0), FillStyle.OUTLINE));
        try {
            drawing.removeAt(new Point(9, 9));
        } catch (NoSuchElementException e) {
            System.out.println("NoSuchElementException: " + e.getMessage());
        }

        // Собственное проверяемое исключение.
        Drawing emptyDrawing = new Drawing(2);
        try {
            emptyDrawing.printDrawingPlan();
        } catch (EmptyDrawingException e) {
            System.out.println("EmptyDrawingException: " + e.getMessage());
        }

        // Собственное непроверяемое исключение.
        try {
            drawing.add(new Rectangle(2, 3, new Point(1, 1), FillStyle.HATCHED));
        } catch (DrawingFullException e) {
            System.out.println("DrawingFullException: " + e.getMessage());
        }

        // После обработки ошибок рисунок по-прежнему пригоден к работе.
        drawing.removeAt(new Point(0, 0));
        drawing.add(new Rectangle(2, 3, new Point(1, 1), FillStyle.HATCHED));
        System.out.println("После удаления фигуры новая фигура успешно добавлена.");
        System.out.println("Программа завершилась штатно.");
    }
}

