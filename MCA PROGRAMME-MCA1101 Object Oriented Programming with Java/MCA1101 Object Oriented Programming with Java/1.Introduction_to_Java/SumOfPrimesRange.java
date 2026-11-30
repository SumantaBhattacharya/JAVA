import java.util.Scanner;

public class SumOfPrimesRange {
    
    public static boolean primeChecker(int num) {
        
        // A Prime Number is a whole number greater than 1 that can only be divided evenly by exactly two numbers: 1 and itself.

        if (num <= 1) {
            System.out.println("Numbers less than or equal to 1 do not have prime factors.");
            return false;
        }

        // prime numbers start from 2 to num

        //we are just assiming this line every number is divisible by 1 and itself and checking if it is divisble by any other number
        // as i is already starting from 2, we can check if the number is divisible by any number from 2 to num. 
        for (int i = 2; i < num; i++) { // (i < num not equal to skip the number itself!) 
            if (num % i == 0) {// if the number is divided by any other number than itself and 1 its not a prime number
                return false;// i. every number is divisible by 1 and itself
            }
        }
        return true;

    }
    

    public static void main(String[] args) {
        int sum = 0;

        System.out.print("Enter the range:");
        Scanner sc = new Scanner(System.in);
        int range = sc.nextInt();
        
        // instead of giving input, we are iterating i and giving it as input to find the range
        for(int i = 2; i <= range; i++){ // 
            if(primeChecker(i))
                sum = sum + i;
        }

        System.out.println("Sum of primes between 2 and " + range + " is: " + sum);

        sc.close();
    }

}
