package ru.urfu.student.shapes.exception;

// Проверяемое исключение: вызывающий код должен обработать или объявить его.
public class EmptyDrawingException extends Exception {
    public EmptyDrawingException(String message) {
        super(message);
    }
}

