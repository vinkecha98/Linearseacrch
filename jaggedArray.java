package Arrays;
import java.util.Arrays;
public class jaggedArray {

    public static void main(String[] args) {
        
        int arr[][]=new int[5][];  // this line print only row
        arr[0]=new int[2];          // this line print  row and column
        arr[1]=new int [3];
        arr[2]=new int [4];

        arr[0][0]=4;
        arr[0][1]=25;

        arr[1][0]=22;
        arr[1][1]=2;
        arr[1][2]=224;

        arr[2][0]=22;
        arr[2][1]=22;
        arr[2][2]=22;
        arr[2][3]=22;

        for (int i=0; i<arr.length;i++){   // length  is return to print total num rows 
            System.out.println(Arrays.toString(arr[i]));  // Arrays.to String is print to convert the 1D arrays is readable to print total num of rows
        }


    }
}