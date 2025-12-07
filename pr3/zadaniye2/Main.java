package ru.mirea.egor.pr3.zadaniye2;

public class Main {
    public static void main(String[] args) {
        MovablePoint points = new MovablePoint(0, 5, 3, 2);
        System.out.println(points);
        points.moveRight();
        points.moveUp();
        System.out.println(points);
    }
}