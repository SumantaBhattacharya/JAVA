import java.util.Scanner;

public class MinCurrencyNotes {
    /*6. Consider a currency system in which there are notes of seven denominations, namely, Re.1, 
Rs. 2, Rs.5, Rs.10, Rs. 50 and Rs. 100. If a sum of Rs. N is entered through the keyboard, and 
writes a program to compute the smallest number of notes that will combine to give Rs. N.*/
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the amount (Rs. N): ");
        int n = sc.nextInt();//69

        if (n < 0) {
            System.out.println("Please enter a non-negative amount.");
            sc.close();
            return;
        }

        int totalNotes = 0;

        // always pick the largest note that fits
        if (n >= 100) {
            int notes100 = n / 100;
            System.out.println("Rs. 100 notes : " + notes100);
            totalNotes += notes100;
            n = n % 100;
        }
        if (n >= 50) {// 69>50
            int notes50 = n / 50;// 69/50=1
            System.out.println("Rs.  50 notes : " + notes50);
            totalNotes += notes50; // 0+1
            n = n % 50; // 69 % 50 = 19
        }
        if (n >= 10) {// 19>10 
            int notes10 = n / 10; // 19/10=1
            System.out.println("Rs.  10 notes : " + notes10);
            totalNotes += notes10; // 1+1=2
            n = n % 10; // 19 % 10 = 9
        }
        if (n >= 5) { // 9 >= 5
            int notes5 = n / 5; // 9/5=1
            System.out.println("Rs.   5 notes : " + notes5);
            totalNotes += notes5; // 2+1=3
            n = n % 5; // 9 % 5 = 4
        }
        if (n >= 2) {
            int notes2 = n / 2; // 4/2=2
            System.out.println("Rs.   2 notes : " + notes2);
            totalNotes += notes2; // 3+2=5
            n = n % 2; // 4 % 2 = 0
        }
        if (n >= 1) {
            int notes1 = n / 1;
            System.out.println("Rs.   1 notes : " + notes1);
            totalNotes += notes1;
        }

        System.out.println("Total notes required: " + totalNotes);
        sc.close();
    }
}