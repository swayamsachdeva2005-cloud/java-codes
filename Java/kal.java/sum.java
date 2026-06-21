import java.util.Scanner;
class base{
   
    int find(int num)
    { int sum=0;
        while(num>0)
        { 
           
            int r=num%10;
            sum+=r;
            num=num/10;
        }
        return sum;
    }
    void display( int sum)
    {
        System.out.println(sum);
    }
}

class sum{
    public static void main(String args[])
    {
        base s1=new base();
        Scanner var1=new Scanner(System.in);
        System.out.println("enter number");
        int n=var1.nextInt();
        int a=s1.find(n);
        s1.display(a);
    }
}
