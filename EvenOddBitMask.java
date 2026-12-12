import java.util.*;
public class EvenOddBitMask {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int num = sc.nextInt();
        int bitMask = 1;
        if((num & bitMask) == 0){
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }
    }
}
//  easy way to check the number is even or odd
