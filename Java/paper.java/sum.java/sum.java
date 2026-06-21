
class base{
    int num=198;
    int find()
    { int sum=0;
        while(num>0)
        { 
           
            int r=num%10;
            sum+=r;
            num=num/10;
        }
        return sum;
    }
    void display( int sum)
    {
        System.out.println(sum);
    }
}

class sum{
    public static void main(String args[])
    {
        base s1=new base();
        int a=s1.find();
        s1.display(a);
    }
}
