interface a
{
    static void ds()
    {
        System.out.println("welcome coders");
    }
}
class inter implements a
{
    public static void main(String[] args) {
        inter t=new inter();
        a.ds();
       

    }
}