package ru.evstafeva.main.lines;

import ru.evstafeva.main.annotations.Cache;

@Cache({"x1", "x2", "y1", "y2"})
public class Line6 {
    private double x1, y1, x2, y2;

    public Line6 (double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    public void printCoordinates() { // текстовый вывод
        System.out.println("Линия от (" + x1 + "," + y1 + ") до (" + x2 + "," + y2 + ")");
    }
}