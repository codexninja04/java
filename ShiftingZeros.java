public class ShiftingZeros {
    public static void main(String[] args) {
        int[] arr = {1,2,0,3,4,5,0};
        ShiftingZeros(arr);
        for (int num:arr) {
            System.out.println(num + " ");
        }

    }
    public static void ShiftingZeros(int[] arr) {
        int index = 0;
        for (int i = 0;i<arr.length;i++) {
            if(arr[i] !=0) {
                arr[index] = arr[i];
                index++;
            }
        }
        while ( index < arr.length) {
            arr[index] = 0;
            index++;
        }
    }
}
