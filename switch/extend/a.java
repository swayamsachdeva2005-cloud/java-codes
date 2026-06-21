class f
{
    void show()
    {
        System.out.println("hello");
    }
}
class g extends f
{
    void get()
    {
        System.out.println("fixed");
    }
}
class a
{
    public static void main(String[] args) {
        g s1=new g();
        s1.get();
    }
}