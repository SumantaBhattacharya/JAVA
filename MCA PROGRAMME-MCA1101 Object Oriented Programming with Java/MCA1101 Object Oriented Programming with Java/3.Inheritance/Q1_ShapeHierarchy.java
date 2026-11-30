// package 3.Inheritance;

/* 1. Write an inheritance hierarchy for classes Quadrilateral, Trapezoid, Parallelogram, Rectangle 
and  Square.  Use  Quadrilateral  as  the  super  class  of  the  hierarchy.  Specify  the  instance 
variables  and methods for each class. The private instance  variables of Quadrilateral should 
be the x-y coordinate pairs for the four endpoints of the Quadrilateral. Write a program that 
instantiates objects of your classes and outputs each object's area (except Quadrilateral). */

// The private instance  variables of Quadrilateral should  be the x-y coordinate pairs for the four endpoints of the Quadrilateral.
class Quadrilateral{
    // Quadrilateral: any shape with 4 sides. Sides can be any length and angles
    private double x1, y1, x2, y2, x3, y3, x4, y4;

    public Quadrilateral(double x1, double y1, double x2, double y2, double x3, double y3, double x4, double y4) {
        this.x1 = x1;  
        this.y1 = y1;

        this.x2 = x2;  
        this.y2 = y2;

        this.x3 = x3;  
        this.y3 = y3;

        this.x4 = x4;  
        this.y4 = y4;
    }

    // getters are used to read a private values to subclasses
    public double getX1() { 
        return x1; 
    }

    public double getY1() { 
        return y1; 
    }

    public double getX2() { 
        return x2; 
    }

    public double getY2() { 
        return y2; 
    }

    public double getX3() { 
        return x3;
    }

    public double getY3() { 
        return y3; 
    }

    public double getX4() { 
        return x4; 
    }

    public double getY4() { 
        return y4; 
    }

    // distance = √[(bx − ax)² + (by − ay)²]
    public double distance(double ax, double ay, double bx, double by) {
        return Math.sqrt(Math.pow(bx - ax, 2) + Math.pow(by - ay, 2));
    }
}

class Trapezoid extends Quadrilateral {
    // A Trapezoid is a Quadrilateral = ½ × (top + bottom) × height.
    private double base1, base2, height;

    public Trapezoid(double x1, double y1, double x2, double y2, double x3, double y3, double x4, double y4) {
        super(x1, y1, x2, y2, x3, y3, x4, y4);
    }

    // this calculates the distance of x1, y1, x2, y2
    // base1 = √[(x2 − x1)² + (y2 − y1)²]
    public double getBase1() {
        base1 = distance(getX1(), getY1(), getX2(), getY2());
        return base1;
    }

    // base2 = √[(x4 − x3)² + (y4 − y3)²]
    public double getBase2() {
        base2 = distance(getX4(), getY4(), getX3(), getY3());
        return base2;
    }
    
    // Height (the gap between the two bases)
    // height = |y3 − y1|
    // The | | means absolute value (ignore the minus sign), so the height is never negative.
    public double getHeight() {
        height = Math.abs(getY3() - getY1());
        return height;
    }

    // The variables only get a value when a getter runs.
    public double area() {
        return 0.5 * (getBase1() + getBase2()) * getHeight();
    }
    
}

// Parallelogram can either extends Quadrilateral or Trapezoid but if it entends Trapezoid it will inherit base and area which it doesnt need 
class Parallelogram extends Quadrilateral{
    // A Parallelogram is a special Trapezoid a quadrilateral 

    // Area = base × height.
    private double base1, height;

    public Parallelogram(double x1, double y1, double x2, double y2, double x3, double y3, double x4, double y4) {
        super(x1, y1, x2, y2, x3, y3, x4, y4);
    }

    // base1 = √[(x2 − x1)² + (y2 − y1)²]
    public double getBase1() {
        base1 = distance(getX1(), getY1(), getX2(), getY2());
        return base1;
    }

    // height = |y4 − y1|
    public double getHeight() {
        height = Math.abs(getY4() - getY1());
        return height;
    }

    // Area = base × height.
    public double area() {
        return getBase1() * getHeight();
    }

}

class Rectangle extends Parallelogram {
    // A Rectangle is a parallelogram where all four corners are 90°.
    // Area = length × width.

    private double length, width;

    public Rectangle(double x1, double y1, double x2, double y2, double x3, double y3, double x4, double y4) {
        super(x1, y1, x2, y2, x3, y3, x4, y4);
    }

    // rectangle's length is the same as a parallelogram's base
    // length = √[(x2 − x1)² + (y2 − y1)²]
    public double getLength() {
        length = distance(getX1(), getY1(), getX2(), getY2());
        return length;
    }
    
    // width = √[(x3 − x2)² + (y3 − y2)²]
    public double getWidth() {
        width = distance(getX2(), getY2(), getX3(), getY3());
        return width;
    }

    // Area = length × width
    public double area() {
        return getLength() * getWidth();
    }
}

// A Square is a special Rectangle.
// A square is a rectangle with four equal sides
class Square extends Rectangle {
    public Square(double x1, double y1, double x2, double y2, double x3, double y3, double x4, double y4) {
        super(x1, y1, x2, y2, x3, y3, x4, y4);
    }

    // side = √[(x2 − x1)² + (y2 − y1)²]
    public double getSide() {
        // square inherits from Rectangle
        return getLength();
    }

    // Area = side × side = side²
    public double area() {
        return getSide() * getSide();
    }
}

public class Q1_ShapeHierarchy {
    public static void main(String[] args) {
        // for Trapezoid y1 = y2, y3 = y4,
        Trapezoid t = new Trapezoid(0, 0, 10, 0, 8, 5, 2, 5);

        // Parallelogram y1 = y2, y3 = y4
        Parallelogram p = new Parallelogram(0, 0, 8, 0, 10, 4, 2, 4);

        // Rectangle x1 = x4, x2 = x3, y1 = y2, y3 = y4
        Rectangle r = new Rectangle(0, 0, 10, 0, 10, 5, 0, 5);

        // square must satisfy all the rectangle rules plus all four sides must be equal using distance formula
        Square s = new Square(0, 0, 4, 0, 4, 4, 0, 4);

        System.out.println("Area of Trapezoid = " + t.area());
        System.out.println("Area of Parallelogram = " + p.area());
        System.out.println("Area of Rectangle = " + r.area());
        System.out.println("Area of Square = " + s.area());

    }
}