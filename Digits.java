package Arrays;
import java.io.*;
public class Digits{
    public static void main(String args[])throws IOException{
        BufferedReader in=new BufferedReader(new InputStreamReader(System.in));
        int n,c=0;
        System.out.print("Enter the digit: ");
        n=Integer.parseInt(in.readLine());
        while(n!=0){
            c++;
            n=n/10;
        }
        System.out.println("The number of digits in the number is: "+c);
    }
}

