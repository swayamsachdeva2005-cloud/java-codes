class d
{
    void show()
    {
        System.out.println("hello");
    }
}
class c extends d
{
    void show()
    { super.show();
        System.out.println("welcome");
    }
}
class overriding
{
    public static void main(String[] args) {
        c s1= new c();
        s1.show();
    }
}