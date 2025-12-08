package ru.evstafeva.main.lines;

import ru.evstafeva.main.annotations.Default;
import ru.evstafeva.main.annotations.Invoke;

/**
 * Класс Line2 - представляет линию с поддержкой аннотаций Default
 *
 * <p>Содержит координаты начала (x1,y1) и конца (x2,y2) линии.
 * Предоставляет методы для работы с линией.</p>
 */
@Default(Double.class)
public class Line2 {

    /**
     * Описание линии с аннотацией String как типа по умолчанию
     */
    @Default(String.class)
    private Object description;

    private double x1, y1, x2, y2;

    /**
     * Создает новую линию по координатам
     */
    public Line2(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    /**
     * Вычисляет длину линии по формуле расстояния между точками
     */
    @Invoke
    public double getLength() {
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
}
