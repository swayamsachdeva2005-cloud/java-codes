import java.util.Scanner;
public class rev {
    int rev=0;
    int reverse(int num)
    {
        rev=0;
        while(num!=0)
        {
            int r=num%10;
            rev=rev*10+r;
            num=num/10;
        }
        return rev;
    }
    void display()
    {
        System.out.println("reverse of number" + rev);
    }
    public static void main(String[]args)
    {
        Scanner ss=new Scanner(System.in);
        System.out.println("enter number");
        int r=ss.nextInt();
        rev s1=new rev();
        s1.reverse(r);
        s1.display();
    }
}
