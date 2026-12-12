import java.util.*;
public class breakkeyword {
    public static void main (String arg[]) {
        Scanner sc = new Scanner(System.in);
        do { 
            System.out.println("Enter Your Number: ");
            int n = sc.nextInt();
            if (n % 10 == 0) {
                break;
            }
            System.out.println(n);
        } while (true);
    }
}