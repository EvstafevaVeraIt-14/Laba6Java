package ru.evstafeva.main.lines;

import ru.evstafeva.main.annotations.Two;

/**
 * Класс Line5 - линия с аннотацией Two
 * <p>Аннотирован параметрами:</p>
 * <ul>
 *   <li>first = "Линия" (String)</li>
 *   <li>second = 1 (int)</li>
 * </ul>
 */
@Two(first = "Линия", second = 1)
public class Line5 {
    private double x1, y1, x2, y2;

    /**
     * Создает линию по координатам
     */
    public Line5(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    /**
     * Выводит координаты линии в консоль
     */
    public void printCoordinates() {
        System.out.println("Линия от (" + x1 + "," + y1 + ") до (" + x2 + "," + y2 + ")");
    }
}