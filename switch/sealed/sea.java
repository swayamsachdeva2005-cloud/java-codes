sealed class f permits d
{
    void how()
    {
        System.out.println("welcome guys");
    }
}
non-sealed  class d extends f{
 void hi()
 {
    super.how();
    System.out.println("kkkkk");
 }
}
class sea
{
    public static void main(String[] args) {
        d s1=new d();
        s1.hi();
    }
}