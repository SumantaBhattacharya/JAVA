// 7. Write a program for determining whether a number is an Armstrong number or not. 
import java.util.Scanner;

public class ArmstrongNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Negative numbers are not Armstrong numbers.");
            sc.close();
            return;
        }

        calculateArmstrongNumbers(num);
        sc.close();
    }

    public static void calculateArmstrongNumbers(int num) {
        // 153 = 1³ + 5³ + 3³ = 1 + 125 + 27 = 153. 
        // To get the exponent, Count the number of digits
        int n = num;
        int count = 0;
        while (n > 0) {
            count = count + 1;
            n = n / 10;
        }

        int number = num;
        int sum = 0;
        while (number > 0) {
            int Lastdigit = number % 10;
            sum = sum + (int) Math.pow(Lastdigit, count);
            number = number / 10;
        }

        if (sum == num) {
            System.out.println(num + " is an Armstrong number.");
        } else {
            System.out.println(num + " is not an Armstrong number.");
        }
    }
}

// Math.pow Returns double
