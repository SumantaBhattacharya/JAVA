// 5. Write a program to find the prime factors of the given number . (e.g. Input : 315 Output: 3 3 5 7) 
import java.util.Scanner;
public class PrimeFactors {
    // prime factors can never be 0
    // A prime number is a whole number (Any non negative integer) that is greater than one. And has only two factors, 1 and itself. 
    // e.g., 13, 2, 3, 5
    public static int[] getPrimeFactors(int num) {

        if (num <= 1) {
            System.out.println("Numbers less than or equal to 1 do not have prime factors.");
            return new int[0]; // Return an empty array for numbers less than or equal to 1

        }

        // Array to store prime factors
        int[] primeFactors = new int[num]; // Maximum possible size is num
        // int[] devisors = new int[num]; // Maximum possible size is num

        // position
        int count = 0; // Count of number of prime factors

        // prime numbers start from 2 to num
        for (int i = 2; i <= num; i++) {// 315
            while (num % i == 0) {
                primeFactors[count] = i; // Store the factor
                count++;                 // Move to next position
                num = num / i;           // Shrink the number, here i is the devisor
            }
        }

        // Create a new array with the exact size needed
        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            result[i] = primeFactors[i];
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Input a number: ");
        int num = sc.nextInt();

        int[] primeFactors = getPrimeFactors(num);

        for (int i = 0; i < primeFactors.length; i++) {
            System.out.print(primeFactors[i] + " ");
        }

        sc.close();
    }
}
