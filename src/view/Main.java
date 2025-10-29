package view;

import model.*;

public class Main {

    public static void main(String[] args) {
        Shape rect = new Rectangle(5.0, 10.0);
        Shape circle = new Circle(8.5);
        Shape square = new Square(12.0);
        Shape triangle = new Triangle(6.0, 4.0);

        AreaCalculator calculator = new AreaCalculator();

        calculator.calculateArea(rect);
        calculator.calculateArea(circle);
        calculator.calculateArea(square);
        calculator.calculateArea(triangle);

        for (String shape : calculator.getAreas()) {
            System.out.println(shape);
        }
    }
}
