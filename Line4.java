package ru.evstafeva.main.lines;

import ru.evstafeva.main.annotations.Invoke;
import ru.evstafeva.main.annotations.Validate;

@Validate({Double.class, String.class, Integer.class})
public class Line4 {
    private double x1, y1, x2, y2;

    public Line4(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    @Invoke
    public double getLength() {
        return Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));
    }

    public void printCoordinates() { // текстовый вывод
        System.out.println("Линия от (" + x1 + "," + y1 + ") до (" + x2 + "," + y2 + ")");
    }
}

