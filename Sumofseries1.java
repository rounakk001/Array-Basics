package Arrays;
import java.io.*;
public class Sumofseries1{
    public static void main(String args[])throws IOException
    {
        BufferedReader in=new BufferedReader(new InputStreamReader(System.in));
        int n;
        double s=0;
        System.out.print("Enter n:");
        n=Integer.parseInt(in.readLine());
        for(int i=1;i<=n;i++){
            s=s+(i*(i+1));
        }
        System.out.println((int)(s));
    }
}

