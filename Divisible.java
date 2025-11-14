package Arrays;
import java.io.*;
public class Divisible {
    public static void main(String args[])throws IOException
    {
        BufferedReader in=new BufferedReader(new InputStreamReader(System.in));
        int n,c=0,x=0,d=0,k=0;
        for(int i=1;i<10;i++)
        {   System.out.print("Enter the number:");
            n=Integer.parseInt(in.readLine());
            if(n%5==0){
            c=c+1;
            while(n!=0){
                x=n%10;
                break;
            }
            if(x==0)
            d=d+1;
            else
            k=k+1;
            }
            else
            System.out.println("Not divisible");
        

    }
    System.out.println("Numbers divisible by 5 are :"+c);
    System.out.println("Numbers ending with 0 are:"+d);
    System.out.println("Numbers not ending with 0 are:"+k);
    
}
}