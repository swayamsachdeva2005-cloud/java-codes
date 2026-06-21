import java.util.Scanner;
class jk
{
    int x,y;
    jk(int x,int y)
    {
        this.x=x;
        this.y=y;
    }
    int show()
    {
        int result=x+y;
        return result;
    }
    void dis(int m)
    {
        System.out.println(m);
    }

}
class scan{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("enter values of x and y");
        int x= s.nextInt();
        int y= s.nextInt();


        jk s1=new jk(x,y);
        int r=s1.show();
        s1.dis(r);
    }
}