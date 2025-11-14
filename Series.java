package Arrays;
import java.io.*;
public class Series {
    public static void main(String args[])throws IOException
    {
        BufferedReader in=new BufferedReader(new InputStreamReader(System.in));
        int i,n;
        double x;
        System.out.print("Enter number: ");
        n=Integer.parseInt(in.readLine());
        for(i=1;i<=n;i++){
            x=Math.pow(i,2)-1;
            if(i==n)
            System.out.print((int)(x));
            else
            System.out.print((int)(x)+",");
        }


    }
    
}
