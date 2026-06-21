class c
{
    int sum(String days)
    {
       return switch(days)
        {
            case "s","e"->
            {
                System.out.println("welcome");
                yield 1;
            }
            case "d" ->
            {
                System.out.println("goodbye");
                yield 2;
            }
            default->
            {
                System.out.println("Hlooo");
                    yield 0;
            }
        };
    }
}
class Main
{
    public static void main(String[] args) {
        c s1=new c();
        int result=s1.sum("s");
        System.out.println(result);
    }
}