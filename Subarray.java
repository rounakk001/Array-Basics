package Arrays;
import java.util.*;
public class Subarray {
    public static void printsubarray(int numbers[]){
        int l=numbers.length;
        for(int i=0;i<l;i++){
            int start=i;
            for(int j=i;j<l;j++){
                int end=j;
                for(int k=start;k<=end;k++){   //print
                    System.out.print(numbers[k]+" ");  //subarray
                }
                System.out.println();
            }
            System.out.println();
        }
    }
    public static void maxSubarraysum(int numbers[]){ 
        int currSum=0;
        int maxSum=Integer.MIN_VALUE;
        int l=numbers.length;
        for(int i=0;i<l;i++){
            int start=i;
            for(int j=i;j<l;j++){
                int end=j;
                currSum=0;
                for(int k=start;k<=end;k++){  
                    currSum+=numbers[k] ; // sum of subarray
                }
                System.out.println(currSum);
                if(maxSum<currSum){
                    maxSum=currSum;
                }
            }
            
        }
        System.out.println("max sum="+maxSum);
    }

    
    public static void main(String args[]){
        int numbers[]={2,4,6,8,10};
        printsubarray(numbers);
        maxSubarraysum(numbers);

    }
    
}
