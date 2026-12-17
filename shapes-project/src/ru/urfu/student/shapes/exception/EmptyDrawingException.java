package ru.urfu.student.shapes.exception;

// Пустой рисунок нельзя показать.
public class EmptyDrawingException extends Exception {
    public EmptyDrawingException(String message) {
        super(message);
    }
}
