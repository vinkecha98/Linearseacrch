package Arrays;
import java.security.Key;
import java.util.Arrays;

public class multidemensonal {

    public static void main(String[] args) {
        
        int arr[][]=new int[4][5];
         //  first line print rows and second line print column

         arr[0][0]=0;   
         arr[0][1]=1;
         arr[0][2]=3;               
         arr[0][3]=4;
         arr[0][4]=5;

         arr[1][0]=6;
         arr[1][1]=7;
         arr[1][2]=8;
         arr[1][3]=9;
         arr[1][4]=10;

         arr[2][0]=11;
         arr[2][1]=12;
         arr[2][2]=13;
         arr[2][3]=14;
         arr[2][4]=15;

         for (int i=0; i<arr.length;i++){    
            //Key Takeaways
           // ✅ Arrays.toString(arr[i]) → Converts 1D row into a readable string.
            //✅ arr.length → Returns total number of rows in the 2D array.
            //✅ Both are often used together in loops for properly printing a 2D array.

         System.out.println(Arrays.toString(arr[i]));
         }

    }
}
