package ru.urfu.student.shapes.exception;

// Непроверяемое исключение: нарушено ограничение рисунка.
public class DrawingFullException extends RuntimeException {
    public DrawingFullException(String message) {
        super(message);
    }
}

