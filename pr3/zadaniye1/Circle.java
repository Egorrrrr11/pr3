package ru.mirea.egor.pr3.zadaniye1;


public class Circle extends Shape {
    protected double radius;

    public Circle() {
    }

    @Override
    double getArea() {
        return (2 * 3.14 * Math.pow(radius, 2));
    }

    @Override
    double getPerimeter() {
        return (2 * 3.14 * radius);
    }

    @Override
    public String toString() {
        return "circle{" +
                "radius=" + radius +
                ", color='" + color + '\'' +
                ", filled=" + filled +
                '}';
    }

    public Circle(double radius) {
        this.radius = radius;
    }

    public Circle(String color, boolean filled, double radius) {
        super(color, filled);
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}