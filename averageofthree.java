import java.util.Scanner;

public class averageofthree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double A = sc.nextDouble();
        double B = sc.nextDouble();
        double C = sc.nextDouble();
        System.out.println("Average:"+(A+B+C)/3);
    }
}
