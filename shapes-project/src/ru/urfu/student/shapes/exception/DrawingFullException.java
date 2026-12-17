package ru.urfu.student.shapes.exception;

// При заполнении рисунка новые фигуры не добавляются.
public class DrawingFullException extends RuntimeException {
    public DrawingFullException(String message) {
        super(message);
    }
}
