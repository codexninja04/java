import java.util.*;
public class findmaxtwonum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the First Number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the Second number: ");
        int num2 = sc.nextInt();
        if(num1>num2){
            System.out.println("The Number1 is max ");
        }
        else if(num2>num1){
            System.out.println("The Number2 is max ");
        }
        else if(num1==num2){
            System.out.println("The Number are Equal: ");
        }
    }
}

