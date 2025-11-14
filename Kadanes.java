package Arrays;
import java.util.*;
public class Kadanes{
    public static void kadanes(int numbers[]){
        int ms=Integer.MIN_VALUE;
        int sc=Integer.MAX_VALUE; //special case in which all elements are negative
        int cs=0;
        int c=0;
        for(int j=0;j<numbers.length;j++){
            if(numbers[j]<0){
            c++;
            }
        }
        if(c==numbers.length){
            for(int k=0;k<numbers.length;k++){
                if(numbers[k]>ms)
                ms=numbers[k];
            }
            System.out.println("Our max sub array is: "+ms);
        }
        else
        {
        for(int i=0;i<numbers.length;i++){
            cs=cs+numbers[i];
            if(cs<0){
                cs=0;
            }
            ms=Math.max(cs,ms);
        }
            System.out.println("our max subarray is: "+ms);
        }
    }

    
    
    public static void main(String args[]){
        int numbers[]={-2,3,18 };
        kadanes(numbers);

    }
    
}
