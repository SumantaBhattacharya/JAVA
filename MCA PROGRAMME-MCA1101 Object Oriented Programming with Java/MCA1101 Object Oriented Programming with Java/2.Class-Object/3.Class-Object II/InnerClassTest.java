/*4. Create a class with a private field and a private method. Create an inner class with a method
that modifies the outer class field and calls the outer class method. In a second outer class
method, create an object of the inner class and call it’s method, then show the effect on the
outer class object.*/

class OuterClass{
    // private field
    private String name = "Sumanta Bhattacharya";
    private int roll_no = 5;

    // private method
    private void displayPrivateMessage() {
        System.out.println("Outer private method called!");
    }

    // Create an inner class with
    class InnerClass {
        // with a method that modifies the outer class field
        public void modifyOuterClassFields(){
            roll_no = 34;
            // calls the outer class method.
            displayPrivateMessage();
        }
    }

    // In a second outer class method
    public void OuterMethod() {

        System.out.println("Before creating Inner Class object " + roll_no);

        // create an object of the inner class and call it’s method
        InnerClass Inner1 = new InnerClass();

        Inner1.modifyOuterClassFields();

        System.out.println("After creating Inner Class object " + roll_no);
    }
}


public class InnerClassTest {
    public static void main(String[] args) {
        OuterClass Outer1 = new OuterClass();
        Outer1.OuterMethod();
    }
}

/*
Before creating Inner Class object 5
Outer private method called!
After creating Inner Class object 34
*/