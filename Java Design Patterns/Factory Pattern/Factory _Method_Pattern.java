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

        Triangle t1 = new Triangle(5,10,12, 60,60,60);
        System.out.println("Area: "+t1.calculateArea());
        System.out.println("Perimeter: "+t1.calculatePerimeter());
        System.out.println("Is Equilateral: "+t1.isEquilateral());

        /*-------------------------Factory Method Pattern-------------------------*/
        
        ShapeCreator creator = new CircleCreator();

        creator.printArea(5, 0);

        ShapeCreator creator2 = new TriangleCreator();

        creator2.printArea(3, 4);

        ShapeCreator creator3 = new SphereCreator();

        creator3.printArea(5,0);
        
        /*-------------------------Factory Method Pattern-------------------------*/
        
    }
    
}

abstract class Shape{

    public abstract double calculateArea();
    public abstract double calculatePerimeter(); 

    public Shape(){

        
    }

    public boolean is3D(){

        return false;
    }
    
}
/*-------------------------Factory Method Pattern-------------------------*/
abstract class ShapeCreator{

    public abstract Shape createShape(double a, double b);

    public void printArea(double a, double b){

        Shape shape = createShape(a,b);

        System.out.println("Area: " + shape.calculateArea());
    }
}

class CircleCreator extends ShapeCreator{

    @Override
    public Shape createShape(double a, double b){

        return new Circle(a);
    }
    
}

class TriangleCreator extends ShapeCreator {

    @Override
    public Shape createShape(double a, double b) {

        return new Triangle(a, b);
    }
}

class SphereCreator extends ShapeCreator {

    @Override
    public Shape createShape(double a, double b){

        return new Sphere(a);
    }
}

/*-------------------------Factory Method Pattern-------------------------*/

class Circle extends Shape{

    private static double Pi = 3.142; 
    private double radius;
    
    public Circle(double radius){

        if(radius < 0){

            System.out.println("Invalid Radius");
            this.radius = 0.0;
            
        }else{
            
            this.radius = radius;

        }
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
    private List<Double> angles;
    
    public Triangle(double sideA, double sideB, double sideC, double angleA, double angleB, double angleC){

        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
        this.angles = new ArrayList<>(Arrays.asList(angleA, angleB, angleC));
    
    }
    
    public Triangle(double a, double b) {

        this(a,b,Math.hypot(a, b),Math.toDegrees(Math.atan2(a, b)),90.0 - Math.toDegrees(Math.atan2(a, b)),90.0);
  
    }

    public boolean isValidTriangle() {
        if (angles.size() != 3) {
            return false;
        }

        double angleSum = 0;
        for (double angle : angles) {
            if (angle <= 0) {
                return false; // Every angle must be positive
            }
            angleSum += angle;
        }

        boolean validAngles = (angleSum == 180.0);
        boolean validSides = (sideA > 0 && sideB > 0 && sideC > 0)
                && (sideA + sideB > sideC)
                && (sideA + sideC > sideB)
                && (sideB + sideC > sideA);

        return validAngles && validSides;
    }

    public boolean isEquilateral(){

        if(this.sideA == this.sideB && this.sideA == this.sideC){

            return true;
            
        }else{

            return false;
        }
    }

    @Override
    public double calculateArea() {
        // Heron's formula using semi-perimeter (s)
        if (!isValidTriangle()) {
                System.out.println("Cannot calculate area: invalid triangle.");
                return 0.0;
            }
            double s = this.calculatePerimeter() / 2.0;
            return Math.sqrt(s * (s - this.sideA) * (s - this.sideB) * (s - this.sideC));
    }

    @Override
    public double calculatePerimeter() {
        return this.sideA + this.sideB + this.sideC;
    }
}

class Sphere extends Shape {

    private static final double PI = Math.PI;
    private double radius;

    public Sphere(double radius) {
        this.radius = radius;
    }

    @Override
    public boolean is3D() {
        return true;
    }

    @Override
    public double calculateArea() {
        // Surface area of a sphere: 4 * pi * r^2
        return 4 * PI * this.radius * this.radius;
    }

    @Override
    public double calculatePerimeter() {
        // 3D shapes do not have a standard perimeter (returns circumference of great circle or 0)
        return 0;
    }
}
