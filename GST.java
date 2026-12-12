import java.util.*;
class GST {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Price:");
        double Pencil=sc.nextInt();
        double Pen=sc.nextInt();
        double Eraser=sc.nextInt();
        double Sum=Pencil+Pen+Eraser;
        double GST=Sum*0.18;
        System.out.println("GST:"+GST);
        System.out.println("Total:"+(Sum+GST));


    }
    
}
