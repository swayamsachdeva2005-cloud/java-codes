interface hlo
{
    static void f()
    {
        System.out.println("welcome");
    }
    void fun1();
}
class lad
{
    public static void main(String args[])
    {
        hlo t1=()->System.out.println("helloo");
        t1.fun1();
        
    }
}
