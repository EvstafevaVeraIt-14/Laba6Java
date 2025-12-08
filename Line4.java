package ru.evstafeva.main.lines;

import ru.evstafeva.main.annotations.Invoke;
import ru.evstafeva.main.annotations.Validate;

/**
 * Класс Line4 - линия с аннотацией Validate
 */
@Validate({Double.class, String.class, Integer.class})
public class Line4 {
    private double x1, y1, x2, y2;

    /**
     * Создает линию по координатам
     */
    public Line4(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    /**
     * Вычисляет длину линии
     * @invoke автоматический вызов
     */
    @Invoke
    public double getLength() {
        return Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));
    }

    /**
     * Выводит координаты линии в консоль
     */
    public void printCoordinates() {
        System.out.println("Линия от (" + x1 + "," + y1 + ") до (" + x2 + "," + y2 + ")");
    }
}