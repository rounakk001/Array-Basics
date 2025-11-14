package Arrays;
import java.util.*;
public class binary{
    public static int binarysearch(int numbers[],int key){
        int start=0;
        int end=numbers.length-1;
        while(start<=end){
            int mid=end+(start-end)/2;            
            //comaprisons
            if(numbers[mid]==key)
            return mid;
            if(numbers[mid]<key) //right
            start=mid+1;
            if(numbers[mid]>key) //left 
            end=mid-1;
            
        }
        return -1; //if the number is not found
    }
    public static void main(String args[]){
        int numbers[]={1,2,3,6,7,90};
        int key=7;
        System.out.println("index for key is: "+binarysearch(numbers,key));
    }
}      