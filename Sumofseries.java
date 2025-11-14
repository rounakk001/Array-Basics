package Arrays;
import java.io.*;
public class Sumofseries{
    public static void main(String args[])throws IOException
    {
        BufferedReader in=new BufferedReader(new InputStreamReader(System.in));
        int n;
        double s=0;
        System.out.print("Enter n:");
        n=Integer.parseInt(in.readLine());
        for(int i=1;i<=n;i++){
          s=s+Math.pow(i,2);
        }
        System.out.println("Sum of series is:"+(int)(s));
      }}
