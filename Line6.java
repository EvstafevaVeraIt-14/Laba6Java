package ru.evstafeva.main.lines;

import ru.evstafeva.main.annotations.Cache;

/**
 * Класс Line6 - линия с аннотацией Cache
 * <p>Аннотирован для кэширования полей:</p>
 * <ul>
 *   <li>x1</li>
 *   <li>x2</li>
 *   <li>y1</li>
 *   <li>y2</li>
 * </ul>
 */
@Cache({"x1", "x2", "y1", "y2"})
public class Line6 {
    private double x1, y1, x2, y2;

    /**
     * Создает линию по координатам
     */
    public Line6(double x1, double y1, double x2, double y2) {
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