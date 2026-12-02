/*3. Write a program to create a class named Vehicle 
having protected instance variables regnNumber, speed, color, ownerName and 
a method showData ( ) to show “This is a vehicle class”. 
Inherit the Vehicle class into subclasses named Bus and Car 
having individual private instance variables routeNumber in Bus and manufacturerName in Car 
and both of them having showData ( ) method showing all details of Bus and Car respectively 
with content of the super class’s showData ( ) method.*/

// create a class named Vehicle 
class Vehicle{
    // having protected instance variables regnNumber, speed, color, ownerName 
    protected int regnNumber;
    protected int speed;
    protected String color;
    protected String ownerName;

    public Vehicle(int regnNumber, int speed, String color, String ownerName){
        this.regnNumber = regnNumber;
        this.speed = speed;
        this.color = color;
        this.ownerName = ownerName;
    }

    // and a method showData ( ) to show “This is a vehicle class”. 
    public void showData(){
        System.out.println("This is a vehicle class");
    }

}

// Inherit the Vehicle class into subclasses named Bus
class Bus extends Vehicle{
    // having individual private instance variables routeNumber in Bus
    private int routeNumber;
    
    public Bus(int routeNumber, int regnNumber, int speed, String color, String ownerName){
        super(regnNumber, speed, color, ownerName);
        this.routeNumber = routeNumber;
    }
    
    // having showData ( ) method showing all details of Bus respectively with content of the super class's showData() method."
    public void showData(){
        super.showData();

        System.out.println("Bus Registration Number: " + regnNumber);
        System.out.println("Bus Speed: " + speed);
        System.out.println("Bus Color: " + color);
        System.out.println("Bus Owner Name: " + ownerName);
        System.out.println("Bus Route Number: " + routeNumber);
    }

}

// Inherit the Vehicle class into subclasses named Car
class Car extends Vehicle{
    // having individual private instance variables manufacturerName in Bus
    private String manufacturerName;
    
    public Car(String manufacturerName, int regnNumber, int speed, String color, String ownerName){
        super(regnNumber, speed, color, ownerName);
        this.manufacturerName = manufacturerName;
    }
    
    // having showData ( ) method showing all details of Car respectively with content of the super class's showData() method."
    public void showData(){
        super.showData();

        System.out.println("Car Registration Number: " + regnNumber);
        System.out.println("Car Speed: " + speed);
        System.out.println("Car Color: " + color);
        System.out.println("Car Owner Name: " + ownerName);
        System.out.println("Car Manufacturer Number: " + manufacturerName);
    }
}


public class Q3_VehicleInheritance {
    public static void main(String[] args) {
        Bus bus = new Bus(12, 1024, 40, "Yellow", "Heritage Institute of Technology");
        bus.showData();

        Car car = new Car("Taarzan", 34, 60, "purple", "Sumanta Bhattacharya");
        car.showData();
    }
}
