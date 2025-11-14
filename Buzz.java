package Arrays;
import java.io.*;
public class Buzz {
    public static void main(String args[])throws IOException
    {
        BufferedReader in=new BufferedReader(new InputStreamReader(System.in));
        int m,n,x=0;
        System.out.print("Enter value of m:");
        m=Integer.parseInt(in.readLine());
        System.out.print("Enter the value of n:");
        n=Integer.parseInt(in.readLine());
        for(int i=m;i<n;i++){
            while(i!=0){
                x=i%10;
                break;
            }

        
        
        if(x==7 ||i%7==0)
        System.out.print(i+" ");
        else
        continue;
    }
}}
