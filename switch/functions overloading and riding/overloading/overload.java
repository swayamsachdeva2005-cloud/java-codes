class d
{
    void show()
    {
        System.out.println("welcome");
    }
    void show( int x,int y)
    {
        System.out.println("welcome 2");
    }
    void show(int x,int y,int z)
    {
        System.out.println("welcome 3");
    }
}
class overload
{
    public static void main(String[] args) {
        d s1= new d();
        s1.show();
        s1.show(2,3);
        s1.show(1,2,3);
    }
}