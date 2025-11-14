package Arrays;
import java.io.*;
public class Convert{
    public static void main(String args[])throws IOException{
        BufferedReader in=new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter the number you want to reverse: ");
        int a;
        a=Integer.parseInt(in.readLine());
        String b=Integer.toString(a);
        for(int i=b.length()-1;i>=0;i--){
            System.out.print(b.charAt(i));

        }
    }
}

