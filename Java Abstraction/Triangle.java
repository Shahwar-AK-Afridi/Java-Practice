/*
->Write a Java program to create an abstract class Shape with abstract methods calculateArea() and calculatePerimeter(). Create subclasses Circle and Triangle that extend the Shape class and implement the respective methods to calculate the area and perimeter of each shape.

->Write a Java program where the "Triangle" subclass includes a method to determine if it is an equilateral triangle.

->Write a Java program where the "Circle" subclass implements a method to calculate circumference.

->Write a Java program where the "Shape" class includes a method to determine if the shape is 2D or 3D.

->Write a Java program where the "Triangle" subclass adds an attribute for angles and checks if it forms a valid triangle.
*/
import java.util.*;

public class Main{

    public static void main(String args[]){

        Circle c1 = new Circle(5);
        System.out.println("Area: "+c1.calculateArea());
        System.out.println("Perimeter: "+c1.calculatePerimeter());

        Triangle t1 = new Triangle(5,10,12);
        System.out.println("Area: "+t1.calculateArea());
        System.out.println("Perimeter: "+t1.calculatePerimeter());
        
    }
    
}

abstract class Shape{

    public abstract double calculateArea();
    public abstract double calculatePerimeter(); 

    public Shape(){

        
    }
    
}

class Circle extends Shape{

    private static double Pi = 3.142; 
    private double radius;
    
    public Circle(double radius){

        this.radius = radius;
    }

    @Override
    public double calculateArea(){

        double area = Circle.Pi * this.radius * this.radius; 
        return area;
    }

    @Override
    public double calculatePerimeter(){

        double sumOfAllSides = 2 * Circle.Pi * this.radius;
        return sumOfAllSides;
        
    }
}

class Triangle extends Shape{

    private double sideA;
    private double sideB;
    private double sideC;
    
    public Triangle(double sideA, double sideB, double sideC){

        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    
    }

    @Override
    public double calculateArea() {
        // Heron's formula using semi-perimeter (s)
        double s = this.calculatePerimeter() / 2.0;
        return Math.sqrt(s * (s - this.sideA) * (s - this.sideB) * (s - this.sideC));
    }

    @Override
    public double calculatePerimeter() {
        return this.sideA + this.sideB + this.sideC;
    }
}
