package Arrays;
import java.util.*;
public class Bubble 
{
    public static void bubblesort(int a[])
    {
        for(int i=0;i<a.length;i++)
        {
            
                for(int j=0;j<a.length-1-i;j++)
                {
                    if(a[j]>a[j+1]){
                        int temp=a[j];
                        a[j]=a[j+1];
                        a[j+1]=temp;
                    }
                }
            }

                for(int k=0;k<a.length;k++){
                    System.out.print(" "+a[k]);
                }
            }
    public static void main(String args[]){
        int arr[]={1,3,2,5,4};
        bubblesort(arr);

    }
    
}

