package ru.urfu.student.shapes.model;

public enum FillStyle {
    SOLID("Сплошная"),
    HATCHED("Штриховка"),
    OUTLINE("Только контур");

    private final String displayName;

    FillStyle(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String drawingInstruction() {
        return switch (this) {
            case SOLID -> "Закрасить всю внутреннюю область";
            case HATCHED -> "Заполнить внутреннюю область параллельными линиями";
            case OUTLINE -> "Нарисовать только границу фигуры";
        };
    }
}

