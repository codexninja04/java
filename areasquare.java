import java.util.Scanner;
public class areasquare{
    public static void main(String[] args) {
        int A;
         Scanner sc = new Scanner(System.in);
         System.out.println("enter the value:");
         A=sc.nextInt();
         double square= Math.pow(A,2);
         System.out.println("Square:"+square);
    }
}
