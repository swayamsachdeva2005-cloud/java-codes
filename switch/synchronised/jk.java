class a 
{
    static int count =0;
    synchronized void func1()
    {
        count++;
        System.err.println(count);
    }
}
class jk
{
    public static void main(String args[])
    {
       a c=new a();
       Thread t1=new Thread(()->
    {
        for(int i=0;i<10;i++)
        {
             System.out.println("t1");
            c.func1();
            System.out.println("t1");
        }
    });
        Thread t2=new Thread (()->
    {
        for(int i=0;i<10;i++)
        {
            c.func1();
        }
    });
    t1.start();
    t2.start(); 
    try{
    t1.join();
    t2.join();
    }
    catch(InterruptedException e)
    {
        e.printStackTrace();
    }
    }
}