package figures.impl;

import figures.Figure;

public class Square implements Figure {
    private final int a;

    public Square(int a) {
        this.a = a;
    }

    @Override
    public double calcArea() {
        return (double) a * a;
    }

    @Override
    public String toString() {
        return "Square{" +
                "a=" + a +
                '}';
    }

}
