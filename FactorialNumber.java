import java.util.*;
public class FactorialNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int n = sc.nextInt();
        long factorial = 1;
        if (n < 0) {
            System.out.println("Factorial exits only for positive number.");
        } else {
            for(int i = 1;i <= n ;i++) {
                factorial = factorial * i;
            }
            System.out.println("Factorial of " + n + "is : " + factorial);
        }
        sc.close();
    }
    
}
