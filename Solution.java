import java.util.Scanner;

abstract class Calculator {
    public abstract int add(int a, int b);
}

class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        Calculator adder = new Calculator() {
            @Override
            public int add(int a, int b) {
                if (a <= 0 || b <= 0 || a >= 100000 || b >= 100000) {
                    throw new IllegalArgumentException("Numbers must be between 0 and 100000");
                }
                return a + b;
            }
        };
        
        System.out.print("Enter first integer (a): ");
        int a = sc.nextInt();
        System.out.print("Enter second integer (b): ");
        int b = sc.nextInt();
        
        int sum = adder.add(a, b);
        System.out.println("Sum: " + sum);
        
        sc.close();
    }
}

