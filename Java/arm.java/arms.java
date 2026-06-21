import java.util.Scanner;
class base
{
    int find(int n)
    {
        int sum=0;
        while (n>0) { 
            int a=n%10;
            sum=sum+a*a*a;
            n=n/10;
        }
        return sum;
    }
    void display(int a,int b)
    {
        if (a==b)
        {
            System.out.println("number is armstrong");
        }
        else{
            System.out.println("number is not a armstrong");
        }
    }
}
class arms{
    public static void main(String args[])
    {
        base s1=new base();
        Scanner var1=new Scanner(System.in);
        System.out.println("enter number");
        int n=var1.nextInt();
        int num;
        num=n;
        int s=s1.find(num);
        s1.display(n,s);


    }
}
