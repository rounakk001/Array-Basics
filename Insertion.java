package Arrays;
import java.util.*;
public class Insertion
{
    public static void insertionsort(int a[])
    {
        for(int i=1;i<a.length;i++)
        {
            int curr=a[i];
            int prev=i-1;
            //finding out current position
            while(prev>=0 && a[prev]>curr ){
                a[prev+1]=a[prev];
                prev--;
            }
            a[prev+1]=curr; //insertion
        }
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
            
    }
    public static void main(String args[]){
        int arr[]={1,3,2,5,4};
        insertionsort(arr);

    }
    
}

