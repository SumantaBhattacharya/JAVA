/*4. (a) Show that an inner class has access to the private elements of its outer class. Determine whether the reverse is true.	[(CO3)(Analyze/IOCQ)]
Yes, an inner class has full access to the private members of its outer class. However, the reverse is not true;*/

class Outer {
    private int data = 100; // Private member of outer class

    class Inner {
        private int innerVar = 200;

        void display() {
            System.out.println("Yes, an inner class has full access to the private members of its outer class: " + data);
        }
    }

    // reverse - the outer class has access to the private elements of its inner class?
    void show() {
        Outer.Inner inner1 = new Inner();
        inner1.display();
        System.out.println(inner1.innerVar); 
    }
}