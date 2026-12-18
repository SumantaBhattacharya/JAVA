```java

/*Create an interface with at least one method, 
in its own package. Create a class in a separate package. 
Add a protected inner class that implements the interface. 
In a third package, inherit from your class and, inside a method, 
return an object of the protected inner class, 
up casting to the interface during the return.*/

// p1/Greeter.java
package p1;

// a class can have default or public access modifier same implies to interface
public interface A {
    void greet();
}

// File 2: p2/Outer.java
package p2;

import p1.A;

public class B {
    protected class Inner implements A {
        public void getGreetings() {
            System.out.println("Hello World");
        }
    }
}

// In a third package, inherit from your class and, inside a method, 
// return an object of the protected inner class, 
// up casting to the interface during the return.
package p3;

import p1.Greetings;
import p2.Greeter;

public class C extends B {
    public Greetings returnInstance(){
        return new Inner(); 
    }

    public static void main(String[] args) {
        // Greeter greet1 = new Greeter();
        // Greeter.Inner i1 = greet1.new Inner();

        // i1.greet();

        C i = new C();
        A g = i.getGreetings();
        g.greet();

    }
}
```