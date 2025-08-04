package Arrays;
import java.util.Arrays;
public class singleArray {
    public static void main(String[] args) {
        
        int arr[]={0,1,2,3,4,5,6,7,8,9};

        arr[0]=1;
        arr[1]=2;
        arr[2]=3;
        arr[3]=4;
        arr[4]=5;
        arr[5]=6;
        for (int i=0;i<arr.length;i++){

            System.out.println(Arrays.toString(arr));
        
        }
    }
    
}
