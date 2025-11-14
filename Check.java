package Arrays;
import java.io.*;
public class Check{
    public static void main(String args[])throws IOException{
        BufferedReader in=new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter the character ");
        int a=in.read();
        if(Character.isUpperCase(a)==true)
        System.out.println("yes the character is in uppercase");
        else if(Character.isLowerCase(a)==true)
        System.out.println("yes the character is in lower case");
        else
        System.out.println("the character is any special charcter");

        }

    }
    
