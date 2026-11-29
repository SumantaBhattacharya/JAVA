/*3. Write a program that defines a class with one static variable called cnt. Create two or more
objects of the class. The class also contains a method that increments the cnt variable
whenever a new instance of the class is created. Write a driver class to test the above class.*/

// defines a class
class CounterTest{
    // one static variable called cnt
    static int cnt = 0;

    public CounterTest(){
        // cnt variable increments whenever a new instance of the class is created.
        incrementCounter();// it automatically calls without even calling the method
    }
    
   // method that increments the cnt variable
   public void incrementCounter(){
        cnt = cnt + 1;
   }

}

public class StaticCounter {
    public static void main(String[] args) {
        System.out.println("Initial cnt: " + CounterTest.cnt); 

        // Create two or more objects of the class
        CounterTest c1 = new CounterTest();
        System.out.println("After creating object 1, cnt = " + CounterTest.cnt);

        // Creating second object
        CounterTest c2 = new CounterTest();
        System.out.println("After creating Object 2, cnt = " + CounterTest.cnt);

        // Creating third object
        CounterTest c3 = new CounterTest();
        System.out.println("After creating Object 3, cnt = " + CounterTest.cnt);
    }
}

/*
Initial cnt: 0
After creating object 1, cnt = 1
After creating Object 2, cnt = 2
After creating Object 3, cnt = 3
*/