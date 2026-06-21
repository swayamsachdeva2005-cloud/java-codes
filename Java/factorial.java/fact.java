import java.util.Scanner;
class base
{
    int find(int n)
    {
        int fact=1;
        while(n>0)
        {
            fact=fact*n;
            n--;
        }
        return fact;
    }
    void display(int n)
    {
        System.out.println(n);
    }
}
class fact{
    public static void main(String[] args) {
        
    
    base s1=new base();
    Scanner var1=new Scanner(System.in);
    System.out.println("enter number");
    int n= var1.nextInt();
    int a=s1.find(n);
    s1.display(a);
    

    }
}