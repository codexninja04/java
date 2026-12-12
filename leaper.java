import java.util.*;
public class leaper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the year: ");
        int year=sc.nextInt();
        if(year % 400 ==0 && year % 4 == 0 && year % 100 !=0){
            System.out.println("leap year:"+year);
        }
        else{
            System.out.println("Not Leap Year:"+year);
        }
        
    }
}
