/*5. Create a class containing an inner class that itself contains an inner class. Repeat this using
static inner class. What are the names of the .class files produced by the compiler?*/

// 1. Multilevel Non-Static Inner Classes
class OuterNonStatic{
    public class InnerNestedClassOuterNonStatic_1 {
        public class InnerNestedClassOuterNonStatic_2 {
            public void show() {
                System.out.println("Inside Multi-level Non-Static InnerTwo");
            }    
        }    
    }
}

class OuterStatic{
    public static class InnerNestedClassOuterStatic_1 {
        public static class InnerNestedClassOuterStatic_2 {
            public void show() {
                System.out.println("Inside Multi-level Static InnerTwo");
            }  
        }
    }
}

public class NestedClassTest {
    public static void main(String[] args) {
        // Testing Non-Static Inner Classes
        OuterNonStatic OuterNonStatic1 = new OuterNonStatic();
        OuterNonStatic.InnerNestedClassOuterNonStatic_1 InnerNestedClassOuterNonStatic1 = OuterNonStatic1.new InnerNestedClassOuterNonStatic_1();
        OuterNonStatic.InnerNestedClassOuterNonStatic_1.InnerNestedClassOuterNonStatic_2 InnerNestedClassOuterNonStatic2 = InnerNestedClassOuterNonStatic1.new InnerNestedClassOuterNonStatic_2();
        InnerNestedClassOuterNonStatic2.show();

        // Testing Static Inner Classes
        OuterStatic.InnerNestedClassOuterStatic_1.InnerNestedClassOuterStatic_2 InnerNestedClassOuterStatic2 = new OuterStatic.InnerNestedClassOuterStatic_1.InnerNestedClassOuterStatic_2();
        InnerNestedClassOuterStatic2.show();
    }
}
/*
Inside Multi-level Non-Static InnerTwo
Inside Multi-level Static InnerTwo
*/