// separate the digits, 
// find the factorial of each, 
// sum them, and compare.

import java.util.Scanner;

public class Pearson {

    public static int calculateFactorial(int num){
        // the factorial calculation always starts with 1.
        int factorial = 1;
        for (int i = 1; i <= num; i++) {
            factorial = factorial * i;
        }
        return factorial;
    }

    public static int PearsonNumberChecker (int num){
        int sum = 0;

        // run untill all numbers are seperated, we are reducing one by one each
        while(num > 0){
            // separate the last digit
            int lastDigit = num % 10;
            // find the factorial of the last digit
            int factorial = calculateFactorial(lastDigit);
            // sum the factorial
            sum = sum + factorial;
            // remove the last digit from the number
            num = num / 10;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input a number: ");
        int num = sc.nextInt();

        int sum = PearsonNumberChecker(num);

        if(sum == num){
            System.out.println(num + " is a Pearson number.");
        }else{
            System.out.println(num + " is not a Pearson number.");
        }

        sc.close();
    }
}