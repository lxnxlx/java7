package ru.urfu.student.shapes.model;

public enum FillStyle {
    SOLID("Сплошная"),
    OUTLINE("Контур");

    private final String title;

    FillStyle(String title) {
        this.title = title;
    }

    // В зависимости от заливки меняется инструкция для рисования.
    public String instruction() {
        return switch (this) {
            case SOLID -> title + " — закрасить фигуру";
            case OUTLINE -> title + " — обвести границу";
        };
    }
}
