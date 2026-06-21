class thread1 extends Thread{
    void run()
    {
        int i=0;
        for(i=0;i<6;i++)
        {
            System.out.println("i");
        }
    }
}
class thread2 extends Thread{
    void run()
    {
        int i=0;
        for(i=0;i<6;i++)
        {
            System.out.println("i");
        }
    }
}
class ths
{
    public static void main(String[] args) {
        thread1 t1=new thread1();
        thread1 t2=new thread2();
        t1.start();
    }
}