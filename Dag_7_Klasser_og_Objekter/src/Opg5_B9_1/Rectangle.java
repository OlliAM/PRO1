package Opg5_B9_1;

import java.awt.geom.Area;

public class Rectangle {
    private double width;
    private double height;

    public Rectangle() {
        width = height = 1;
    }

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return width * 2 + height * 2;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public String toString() {
        return "Width: " + width + "\nHeight: " + height + "\nArea: " + getArea() + "\nPerimiter: " + getPerimeter() + "\n";
    }
}
