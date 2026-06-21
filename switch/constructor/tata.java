class  a
{
    int age;
    String name;
    a()
    {
        System.out.println("hello");
    }
    a(int x,int y)
    {
        int c=x+y;
        System.out.println(c);
    }
    a(String name,int age)
    {
        this.name=name;
        this.age=age;
    }
    void get()
    {
        System.out.println(name);
    }
    a(a other)
    {
        System.out.println("welcome");
        System.err.println( other.name);
    }
}
class tata
{
    public static void main(String[] args) {
        a s1= new a();
        a s2=new a(2,5);
        a s3=new a("sam",5);
        System.out.println(s3.name);
        s1.get();
        a s4=new a(s3);
    }
}