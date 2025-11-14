package Arrays;
import java.io.*;
class Prime{
    public static void main(String args[])throws IOException
    {
        int n,i,j;
        BufferedReader in=new BufferedReader(new InputStreamReader(System.in));
        for(i=1;i<=20;i++){
            int c=0;
            System.out.print("enter number:"+" ");
            n=Integer.parseInt(in.readLine());
            for(j=1;j<=n;j++)
            {
                if(n%j==0){
                    c=c+1;
                }
            }
                if(c==2){
                    System.out.println("number="+n);
                }
                else
                System.out.println("not prime");
            


        }
    }
}
