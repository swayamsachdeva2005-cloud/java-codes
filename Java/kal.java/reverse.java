class base{
    int revs(int num)
    {
        int rev=0;
        while(num>0)
        {
            int r=num%10;
            rev=rev*10+r;
            num=num/10;
        }
        return rev;
    }
    void display(int n)
    {
        System.out.println(n);
    }
}
class reverse{
    public static void main(String args[])
    {
        base s1=new base();
        int n=s1.revs(123);
        s1.display(n);

    }
}