package Arrays;
import java.io.*;
public class Harshad{
    public static void main(String args[])throws IOException{
        BufferedReader in=new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter the number you want to check ");
        int a,s=0;
        a=Integer.parseInt(in.readLine());
        int n=a;
        while(a!=0)
        {
            int x=a%10;
            s=s+x;
            a=a/10;


        }
        if(n%s==0)
        System.out.println("yes the number is harshad");
        else
        System.out.println("No the number is not harshad");
    }
}
