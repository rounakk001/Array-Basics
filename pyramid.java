package Arrays;
import java.io.*;
class Pyramid{
    public static void main(String args[])throws IOException
    {
        BufferedReader in=new BufferedReader(new InputStreamReader(System.in));
        int a;
        System.out.print("Enter the number of rows:");
        a=Integer.parseInt(in.readLine());
        for(int i=0;i<a;i++){
            for(int j=a;j>i;j--){
                
                System.out.print("#");
            }
            System.out.println();
        }

    }
}