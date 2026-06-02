package com.example;

 public class kub {
    private double side;

    public kub(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Кубийн талын урт 0-ээс их байх ёстой.");
        }
        this.side = side;
    }

    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Кубийн талын урт 0-ээс их байх ёстой.");
        }
        this.side = side;
    }

    public double getVolume() {
        return side * side * side;
    }

    public double getFaceArea() {
        return side * side;
    }
    public void printInfo() {
        System.out.println("Кубийн талын урт: " + side);
        System.out.println("Эзлэхүүн: " + getVolume());
        System.out.println("Нэг талын талбай: " + getFaceArea());
    }
}
