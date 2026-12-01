/*2. Create a general class ThreeDObject and derive the classes Box, Cube, Cylinder and Cone 
from it. The class ThreeDObject has methods wholeSurfaceArea ( ) and  volume ( ). Override 
these two methods in each of the derived classes to calculate the volume and whole surface 
area of each type of three-dimensional objects. The dimensions of the objects are to be taken 
from the users and passed through the respective constructors of each derived class.  Write a 
main method to test these classes.  */

// Create a general class ThreeDObject

import java.util.Scanner;

class ThreeDObject{
    // The class ThreeDObject has methods wholeSurfaceArea ( ) and  volume ( ).

    double wholeSurfaceArea(){
        return 0.0;
    }

    double volume(){
        return 0.0;
    }

}

// derive the classes Box
class Box extends ThreeDObject {
    // Whole surface area 2(l*w + l*h + w*h)
    // volume l × w × h

    private double length, width , height;

    public Box(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    // Whole surface area 2(l*w + l*h + w*h)
    double wholeSurfaceArea(){
        return 2 * (length * width + height * height * width * height);
    }

    // volume l × w × h
    double volume(){
        return length * width * height;
    }

}

// derive the classes Cube from ThreeDObject.
class Cube extends ThreeDObject{
    // Whole surface area 6a²
    // Volume a³
    private double side;

    public Cube(double side){
        this.side = side;
    }

    // Whole surface area 6a²
    double wholeSurfaceArea(){
        return 6 * side * side;
    }

    // Volume a³
    double volume(){
        return side * side * side;
    }

}

// derive the class Cylinder  from ThreeDObject.
class Cylinder{
    // Cylinder Whole surface area 2πr(r + h)
    // Volume πr²h

    private double radius, height;

    public Cylinder(double radius, double height){
        this.radius = radius;
        this.height = height;
    }

    // Cylinder Whole surface area 2πr(r + h)
    double wholeSurfaceArea(){
        return 2 * Math.PI * radius * (radius + height);
    }

    // Volume πr²h
    double volume(){
        return Math.PI * radius * radius * height;
    }
}

// derive the class  from ThreeDObject.
class Cone{
    // Cone Whole surface area πr(r + l)
    // Volume ⅓πr²h
    private double radius, height;

    public Cone (double radius, double height){
        this.radius = radius;
        this.height = height;
    }

    // slang height = r² + h²
    double slangHeight(){
        double slangHeight = radius * radius + height * height;
        return slangHeight;
    }

    // Cone Whole surface area πr(r + l)
    double wholeSurfaceArea(){
        return Math.PI*radius*(radius + slangHeight());
    }

    // Volume ⅓πr²h
    double volume(){
        return 1/3 * Math.PI * radius * radius * height;
    }
}

public class Q2_ThreeDObject {
    public static void main(String[] args) {
        // The dimensions of the objects are to be taken from the users
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Box length: ");
        double boxLength = sc.nextDouble();
        System.out.print("Enter Box width: "); 
        double boxWidth = sc.nextDouble();
        System.out.print("Enter Box height: "); 
        double boxHeight = sc.nextDouble();

        Box box = new Box(boxLength, boxWidth, boxHeight);

        System.out.printf("Box: Whole Surface Area = %.2f" + box.wholeSurfaceArea());
        System.out.printf("Box: Volume = %.2f%n" + box.volume());

        System.out.print("Enter Cube side: ");
        double cubeSide = sc.nextDouble();
        Cube cube = new Cube(cubeSide);
        
        System.out.printf("Cube: Whole Surface Area = %.2f" + cube.wholeSurfaceArea());
        System.out.printf("Cube: Volume = %.2f%n" + cube.volume());

        System.out.print("Enter Cylinder radius, height: ");
        double cylinderRadius = sc.nextDouble();
        double cylinderHeight = sc.nextDouble();
        Cylinder cylinder = new Cylinder(cylinderRadius, cylinderHeight);
        
        System.out.printf("Cylinder : Whole Surface Area = %.2f" + cylinder.wholeSurfaceArea());
        System.out.printf("Cylinder : Volume = %.2f%n" + cylinder.volume());

        System.out.print("Enter Cone radius, height: ");
        double coneRadius = sc.nextDouble();
        double coneHeight = sc.nextDouble();
        Cone cone = new Cone(coneRadius, coneHeight);
        
        System.out.printf("Cone : Whole Surface Area = %.2f" + cone.wholeSurfaceArea());
        System.out.printf("Cone : Volume = %.2f%n" + cone.volume());

        sc.close();
    }
}
