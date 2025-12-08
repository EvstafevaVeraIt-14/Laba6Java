package ru.evstafeva.main.lines;

import ru.evstafeva.main.annotations.Invoke;

/**
 * Класс Line1 - представляет линию в 2D пространстве
 *
 * <p>Содержит координаты начала (x1,y1) и конца (x2,y2) линии.
 * Предоставляет методы для работы с линией.</p>
 */
public class Line1 {
    private double x1, y1, x2, y2;

    /**
     * Создает новую линию по координатам
     */
    public Line1(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    /**
     * Вычисляет длину линии по формуле расстояния между точками
     */
    @Invoke
    public double getLength() { // рассчёт длины
        return Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));
    }

    /**
     * Выводит координаты линии в консоль
     *
     * <p>Формат: "Линия от (x1,y1) до (x2,y2)"</p>
     */
    public void printCoordinates() { // текстовый вывод
        System.out.println("Линия от (" + x1 + "," + y1 + ") до (" + x2 + "," + y2 + ")");
    }

    /**
     * Выводит длину линии в консоль
     *
     * <p>Формат: "Длина линии: [значение]"</p>
     */
    @Invoke
    public void displayLength() { // вывод длины
        System.out.println("Длина линии: " + getLength());
    }
}

