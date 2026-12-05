class Outer {
    class FirstInner {
        class SecondInner {
            void show() {
                System.out.println("An inner class that itself contains an inner class");
            }
        }
    }
}

class StaticOuter {
    static class FirstStaticInner {
        static class SecondStaticInner {
            void show() {
                System.out.println("A static inner class that itself contains an inner class ");
            }
        }
    }
}

public class InnerAndStaticOuter {
    public static void main(String[] args) {
        Outer outerObj = new Outer();
        Outer.FirstInner firstObj = outerObj.new FirstInner();
        Outer.FirstInner.SecondInner secondObj = firstObj.new SecondInner();
        secondObj.show();

        // No outer object is needed 
        StaticOuter.FirstStaticInner.SecondStaticInner obj = new StaticOuter.FirstStaticInner.SecondStaticInner(); 
        obj.show();

    }
}