package ru.evstafeva.main.lines;

import ru.evstafeva.main.annotations.Invoke;
import ru.evstafeva.main.annotations.Mode;
import ru.evstafeva.main.annotations.ToString;

/**
 * Класс Line3 - линия с аннотацией ToString
 */
@ToString
public class Line3 {
    /**
     * Координата X начала (включена в toString)
     */
    @ToString
    private double x1;

    /**
     * Координата Y начала (включена в toString)
     */
    @ToString
    private double y1;

    /**
     * Координата X конца (включена в toString)
     */
    @ToString
    private double x2;

    /**
     * Координата Y конца (исключена из toString с Mode.NO)
     */
    @ToString(Mode.NO)
    private double y2;

    /**
     * Создает новую линию
     */
    public Line3(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    /**
     * Вычисляет длину линии
     */
    @Invoke
    public double getLength() {
        return Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));
    }
}
