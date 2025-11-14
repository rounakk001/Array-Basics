package Arrays;
import java.util.*;
public class Rotation {
    public static int reverse(int num[],int z,int n)
{    int temp;
    int first=z;
    int last=n-1;
    while(first<last){
         temp = num[last];
         num[last]=num[first];
         num[first]=temp;
         first++;
         last--;
        }
     return 0;


}
    

public static void main(String args[]){
    int num[]={1,2,3,4,5,6};
    int k=2;
    int n=num.length;
    reverse(num,0,n);
    reverse(num,0,k);
    reverse(num,k,n);
    for(int i=0;i<n;i++){
        System.out.print(num[i]);
    }
    


}
}
