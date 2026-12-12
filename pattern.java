/*  *
   **
  ***
 ****
 */    
class pattern {
    public static void main(String[] args) {
        int n = 9;

        for (int i = 0; i < n; i++) {
            // print spaces
            for (int j = 1; j <= n-i; j++) {
                System.out.print(" ");
            }
            // print stars
            for (int k = 1; k <= i; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
