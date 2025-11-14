package Arrays;
import java.io.*;
public class Multi {
    public static void main(String args[])throws IOException
    {
        BufferedReader in=new BufferedReader(new InputStreamReader(System.in));
        int n,i,c=0,d=0,s=0,k=0;
        for(i=1;i<=5;i++){
            System.out.print("Enter the number : ");
            n=Integer.parseInt(in.readLine());
        if(n>0){
        c=c+1;
        s=s+n;
    }
        else{
        d=d+1;
        k=k+n;
        }
    }
    System.out.println("Number of positive numbers are: "+c);
    System.out.println("Sum of positive numbers is: "+s);
    System.out.println("Number of negative numbers are: "+d);
    System.out.println("Sum of negative numbers is: "+k);
    

        
        

    }
    
}
