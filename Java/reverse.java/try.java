import java.util.Scanner;
class try
{
    public static void main(String args[])
    {
        try s1=new try();
        Scanner s=new Scanner(system.in);
        System.out.println("enter number");
        int n=s.nextInt();
        int rev=0;
        while(n>0)
        {
            int r=n%10;
            rev=rev*10+n;
            n=n/10;
        }
 System.out.println(rev);

    }
    
}