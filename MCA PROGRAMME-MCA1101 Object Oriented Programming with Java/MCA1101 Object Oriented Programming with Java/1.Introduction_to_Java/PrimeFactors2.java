import java.util.Scanner;

public class PrimeFactors2 {
    public static void getPrimeFactors(int num, int divisor) {

        // Base case - if the number is reduced to 1
        if (num <= 1) {
            return;
        }
        
        if (num % divisor == 0) {
            System.out.print(divisor + " ");
            getPrimeFactors(num / divisor, divisor);
        }else{
            getPrimeFactors(num, divisor + 1);// Try the next divisor
        }
        
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input a number: ");
        int num = sc.nextInt();

        if (num <= 1) {
            System.out.println("Numbers less than or equal to 1 do not have prime factors.");
            sc.close();
            return;
        }

        getPrimeFactors(num, 2);

        sc.close();
    }
}
