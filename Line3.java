package ru.evstafeva.main.lines;

import ru.evstafeva.main.annotations.Invoke;
import ru.evstafeva.main.annotations.Mode;
import ru.evstafeva.main.annotations.ToString;

@ToString
public class Line3 {
    @ToString
    private double x1;

    @ToString
    private double y1;

    @ToString
    private double x2;

    @ToString(Mode.NO)  // Это поле не будет в toString
    private double y2;

    public Line3(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    @Invoke
    public double getLength() {
        return Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));
    }

}
