package ru.mirea.egor.pr3.zadaniye1;

public class Square extends Shape {
    protected double side;

    public Square() {
    }

    @Override
    double getArea() {
        return (side * side);
    }

    @Override
    double getPerimeter() {
        return (side * 4);
    }

    @Override
    public String toString() {
        return "square{" +
                "side=" + side +
                ", color='" + color + '\'' +
                ", filled=" + filled +
                '}';
    }

    public Square(double side) {
        this.side = side;
    }

    public Square(String color, boolean filled, double side) {
        super(color, filled);
        this.side = side;
    }

    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        this.side = side;
    }
}