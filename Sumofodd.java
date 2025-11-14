package Arrays;
import java.io.*;
class Sumofodd{
    public static void main(String args[])throws IOException{
        BufferedReader in=new BufferedReader(new InputStreamReader(System.in));
        int i,m,n,s=0;
        System.out.print("Enter value of m:");
        m=Integer.parseInt(in.readLine());
        System.out.print("Enter value of n:");
        n=Integer.parseInt(in.readLine());
        if(m>n)
        System.out.println("Invalid input");
        else
        {
            for(i=m;i<n;i++){
                if(i%2!=0)
                {
                    s=s+i;
                }
            }
            System.out.print("sum is:"+s);
        }

    }

}