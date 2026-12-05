class MyClass {
    // Static variable shared by all instances
    static int cnt = 0;

    // Constructor
    MyClass() {
        cnt++;
    }
}

public class Driver {
    public static void main(String[] args) {
        MyClass obj1 = new MyClass();
        System.out.println("After 1st object: " + MyClass.cnt); // Output: 1
        
        MyClass obj2 = new MyClass();
        System.out.println("After 2 objects: " + MyClass.cnt); // Output: 3
    }
}

// came in sem-1 OOPS in java