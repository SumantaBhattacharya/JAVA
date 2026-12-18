// package Stack;
// package MCA1101 Object Oriented Programming with Java.2.Class-Object.2.Class-Object I;

/*1. Create a class Stack that declares a stack and the methods to perform push ( ), pop ( ) and peek( )
operations on the stack. Create two stacks and write a menu-driven program to perform
operations on the two stacks. Whenever the number of elements in the two stacks becomes
equal, a message should automatically be generated displaying the number of elements in each
stack.*/

// Create a class (A Blueprint for creating objects) Stack

import java.util.Scanner;

class Stack {// the stack class cannot be public
    // In Java, creating a class inside another class is allowed
    // In Java, you can apply public, protected, private, or default (package-private) to an inner class.

    // static is something which is shared by all objects
    public static class Node {
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    // If head remains static, both s1 and s2 will share the exact same linked list.
    public Node head; // In a Stack, you only need head. You do not need tail.

    int size;

    // Stack class is not static. It is a normal class
    public Stack(){
        this.size = 0;
    }

    // i. Static methods can access static variables ii. Static methods cannot access instance variables. but i. Instance methods can access both instance and static variables. With Static: No inheritance, no polymorphism
    public void push(int data) {
        Node newNode = new Node(data);

        if (head == null) {// meaning the stack is empty
            head = newNode;

            size++;
        }else{// if the stack is not empty
            // new node 690[69, null] 
            // head -[->420[67,421], 421[68, null]]
            // head -[->690[69, 420], 420[67,421], 421[68, null]]
            newNode.next = head;  
            head = newNode;

            size++;
        }
        
    }

    public void pop(){

        if(head == null){
            System.out.println("Stack is empty, nothing to be popped");
        }else{
            // head is pointing to the first node we have to delete that 
            // if we want to return the popped element store the head.data in a variable then return before increasing the size.
            head = head.next;

            size--;

        }

    }

    public int peek(){
        if(head == null){
            System.out.println("Stack is empty, nothing to be peeked");
            return -1;
        }else{
            return head.data; // head is pointing to the first node
        }
    };

    public int getSize() {
        return size;
    }

    public void display(){
        if(head == null){
            System.out.println("Stack is empty, nothing to be displayed");
        }else{

            Node temp = head;
            while (temp != null) {// temp.next != null) misses the last node
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }

            System.out.println("NULL");

        }
    };

}

// In a single .java file, you can have only ONE public class, and the file name must exactly match that public class's name.
public class TwoStacks {

    private static void checkEqualSize(Stack s1, Stack s2) {
        if (s1.getSize() == s2.getSize()) {
            System.out.println("\n------------------------------------------------");
            System.out.println("NOTIFICATION: Both stacks now have an EQUAL number of elements!");
            System.out.println("Current size of Stack 1: " + s1.getSize());
            System.out.println("Current size of Stack 2: " + s2.getSize());
            System.out.println("------------------------------------------------\n");
        }
    }

    public static void main(String[] args) {

        // to input the data in a stack initialise scanner class
        Scanner sc = new Scanner(System.in);

        // two stack needs its own list.
        Stack stack1 = new Stack();
        Stack stack2 = new Stack();

        // Whenever the number of elements in the two stacks becomes equal, a message should automatically be generated displaying the number of elements in each stack.
        // Java does not allow you to define a method inside another method.

        boolean running = true; 

        while (running) {
            // give user a menu to choose
            System.out.println("\n--- MENU ---");
            System.out.println("1. Push to Stack 1");
            System.out.println("2. Pop from Stack 1");
            System.out.println("3. Peek Stack 1");

            System.out.println("4. Push to Stack 2");
            System.out.println("5. Pop from Stack 2");
            System.out.println("6. Peek Stack 2");

            System.out.println("7. Display Both Stacks");
            System.out.println("8. Exit");
            System.out.print("Enter your choice (1-8): ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to push into Stack 1: ");
                    int val1 = sc.nextInt();
                    stack1.push(val1);
                    checkEqualSize(stack1, stack2);
                    break;
                case 2:
                    stack1.pop();
                    checkEqualSize(stack1, stack2);
                    break;
                case 3:
                    int peek1 = stack1.peek();
                    System.out.println("Top element of Stack 1: " + peek1);
                    break;

                case 4:
                    System.out.print("Enter value to push into Stack 2: ");
                    int val2 = sc.nextInt();

                    stack2.push(val2);
                    checkEqualSize(stack1, stack2);
                    break;
                case 5:
                    stack2.pop();
                    checkEqualSize(stack1, stack2);
                    break;
                case 6:
                    int peek2 = stack2.peek();
                    System.out.println("Top element of Stack 2: " + peek2);
                    break;
                
                case 7:
                    System.out.print("Stack 1: "); stack1.display();
                    System.out.print("Stack 2: "); stack2.display();
                    break;
                case 8:
                    System.out.println("Exiting...");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }

        sc.close();

    }
}

/*

--- MENU ---
1. Push to Stack 1
2. Pop from Stack 1
3. Peek Stack 1
4. Push to Stack 2
5. Pop from Stack 2
6. Peek Stack 2
7. Display Both Stacks
8. Exit
Enter your choice (1-8): 1
Enter value to push into Stack 1: 67

--- MENU ---
1. Push to Stack 1
2. Pop from Stack 1
3. Peek Stack 1
4. Push to Stack 2
5. Pop from Stack 2
6. Peek Stack 2
7. Display Both Stacks
8. Exit
Enter your choice (1-8): 1
Enter value to push into Stack 1: 68

--- MENU ---
1. Push to Stack 1
2. Pop from Stack 1
3. Peek Stack 1
4. Push to Stack 2
5. Pop from Stack 2
6. Peek Stack 2
7. Display Both Stacks
8. Exit
Enter your choice (1-8): 1
Enter value to push into Stack 1: 69

--- MENU ---
1. Push to Stack 1
2. Pop from Stack 1
3. Peek Stack 1
4. Push to Stack 2
5. Pop from Stack 2
6. Peek Stack 2
7. Display Both Stacks
8. Exit
Enter your choice (1-8): 2

--- MENU ---
1. Push to Stack 1
2. Pop from Stack 1
3. Peek Stack 1
4. Push to Stack 2
5. Pop from Stack 2
6. Peek Stack 2
7. Display Both Stacks
8. Exit
Enter your choice (1-8): 3
Top element of Stack 1: 68

--- MENU ---
1. Push to Stack 1
2. Pop from Stack 1
3. Peek Stack 1
4. Push to Stack 2
5. Pop from Stack 2
6. Peek Stack 2
7. Display Both Stacks
8. Exit
Enter your choice (1-8): 4
Enter value to push into Stack 2: 05

--- MENU ---
1. Push to Stack 1
2. Pop from Stack 1
3. Peek Stack 1
4. Push to Stack 2
5. Pop from Stack 2
6. Peek Stack 2
7. Display Both Stacks
8. Exit
Enter your choice (1-8): 4
Enter value to push into Stack 2: 34

------------------------------------------------
NOTIFICATION: Both stacks now have an EQUAL number of elements!
Current size of Stack 1: 2
Current size of Stack 2: 2
------------------------------------------------


--- MENU ---
1. Push to Stack 1
2. Pop from Stack 1
3. Peek Stack 1
4. Push to Stack 2
5. Pop from Stack 2
6. Peek Stack 2
7. Display Both Stacks
8. Exit
Enter your choice (1-8): 6
Top element of Stack 2: 34

--- MENU ---
1. Push to Stack 1
2. Pop from Stack 1
3. Peek Stack 1
4. Push to Stack 2
5. Pop from Stack 2
6. Peek Stack 2
7. Display Both Stacks
8. Exit
Enter your choice (1-8): 7
Stack 1: 68 -> 67 -> NULL
Stack 2: 34 -> 5 -> NULL

--- MENU ---
1. Push to Stack 1
2. Pop from Stack 1
3. Peek Stack 1
4. Push to Stack 2
5. Pop from Stack 2
6. Peek Stack 2
7. Display Both Stacks
8. Exit
Enter your choice (1-8): 8
Exiting...

*/