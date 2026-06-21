import java.util.Scanner;
class fact {
    int num;
    static int f;
    int ans(int num)
    { 
        if(num==0)
        {
            return 1;
        }
        else{
            return num*ans(num-1);
        }
    }
    void srt()
    {
    System.out.println("factorial of number is"+ f);
    }
    public static void main(String args[])
    {
        fact s1=new fact();
        Scanner s=new Scanner(System.in);
        System.out.println("enter number whose factorial you want to know");
        int n=s.nextInt();

        f=s1.ans(n);

        s1.srt();

    }
}