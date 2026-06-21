class v
{
    int check(int x)
    {
        int res= switch(x)
        {
            case 1,2,3,4->
            {
                System.out.println("welcome 1,2,3");
                yield 1;
            }
            case 7,5->
            {
                System.out.println("welcome 13");
                yield 2;
            }
            default ->
            {
                System.out.println("sry");
                yield 34;
            }
        };
        return res;
    }
}
class swi
{
    public static void main(String[] args) {
        v s1=new v();
        int result=s1.check(3);
        System.out.println(result);
    }
}