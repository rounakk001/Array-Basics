package Arrays;
import java.util.*;
public class Selection 
{
    public static void selectionsort(int a[]){
        for(int i=0;i<a.length-1;i++){
            int minpos=i;
            for(int j=i+1;j<=a.length-1;j++){
                if(a[minpos]>a[j]){
                    minpos=j;
                }
            }
            //swap
            int temp=a[minpos];
            a[minpos]=a[i];
            a[i]=temp;
        }
        for(int k=0;k<a.length;k++){
            System.out.print(a[k]);
        }

    }
    
    public static void main(String args[]){
        int arr[]={1,3,2,5,4};
        selectionsort(arr);

    }
    
}

